# Finding Database-per-Service Violations in a Spring Boot Microservice Estate

## 1. Purpose

This document describes a way to identify microservices that violate a database-per-service rule in a Spring Boot system. The system may contain multiple microservices that share databases or schemas, and the goal is to distinguish deliberate shared-data arrangements from direct ownership violations.

The analysis in this document is based on the 23 original Gang-of-Four (GoF) design patterns. Microservice architecture patterns are intentionally not used as the main solution technique.

This is an architecture-analysis problem rather than a single-pattern problem. A GoF pattern can provide a useful implementation structure, but ownership information and evidence decide whether a service actually violates the rule.

## 2. Problem statement

A database-per-service policy can be interpreted in different ways. For this analysis, the working rule is:

> A microservice should not directly read or write a datastore, schema, or table owned by another microservice.

This definition requires an answer to several questions:

- Which deployment unit or application corresponds to a service?
- Which database, schema, and table is owned by which service?
- Which service is directly connecting or issuing statements?
- Is access read-only, write, administrative, or both?
- Is the access normal runtime behavior or a migration, reporting, CDC, or infrastructure operation?
- Which profiles and environments apply?

A database server shared by two services is not automatically a schema or table-sharing violation. The analysis should therefore be precise about the target level:

1. Database server or cluster
2. Database/catalog
3. Schema
4. Table or collection
5. Column or data product

The output should identify both the likely violators and the evidence gaps that prevent a definitive result.

## 3. Scope and policy assumptions

Before designing or running the analyzer, the policy owner should document exceptions and defaults. At minimum:

| Decision | Example policy |
|---|---|
| Read access | Allowed only with an approved data/API exception |
| Write access | Normally prohibited |
| Reporting database | Allowed only by explicit approved replica or feed |
| CDC | Allowed only for specified source and destination services |
| Migration jobs | Allowed for a bounded migration period |
| Shared reference data | Allowed only in an explicitly named shared owner |
| Test and local environments | Reported separately from production |

The analyzer should not silently classify a CDC, reporting, or migration arrangement as a violation. It should match that access against an exception registry and mark the exception as approved or review required.

## 4. What evidence can identify a violator

A robust solution should use several evidence sources rather than one scanner.

### 4.1 Spring and deployment configuration

Relevant inputs include:

- `spring.datasource.url`
- `spring.datasource.username`
- JNDI names
- environment variables
- Kubernetes Secrets and ConfigMaps
- Helm values
- Docker Compose database definitions
- Flyway and Liquibase changelogs
- application property files for all profiles

Configuration may need normalization because the same database can be represented using a URL, JDBC URL, DNS name, JNDI name, or environment-variable reference.

### 4.2 Java and persistence source

Source or bytecode evidence may include:

- `@Entity`, `@Table`, `@SecondaryTable`
- Spring Data repositories
- custom JPA repositories
- `JdbcTemplate` and `NamedParameterJdbcTemplate`
- raw JDBC `Connection`, `Statement`, and `ResultSet`
- native SQL
- persistence units
- repository base-package mappings

A SQL regular expression is not sufficient for all cases. Native SQL can be assembled dynamically, and JPA mappings can be represented in annotations or XML. A parser or AST-based approach is preferable where reliable tooling is available.

### 4.3 Database metadata

With appropriate authorization, the analyzer can collect:

- catalogs and schemas
- table ownership
- table-to-schema mappings
- grants
- stored procedures and triggers
- database object comments or labels
- migration ownership

Ownership metadata may be incomplete or stale. It should be compared with source and runtime evidence.

### 4.4 Runtime and audit evidence

Useful sources include:

- APM database spans
- JDBC connection strings
- database audit logs
- application names in connection metadata
- SQL statement logs
- active session data
- network-flow data

Runtime evidence is important but is not complete: a violation can exist even when the relevant path is not exercised during observation.

### 4.5 Infrastructure evidence

Deployment and infrastructure information can reveal:

- database instances deployed alongside services
- secret sharing
- Kubernetes StatefulSets or persistent volumes
- network policies
- database jobs
- migration pods

Infrastructure evidence can provide context, but it should not alone prove application-level data access.

## 5. The principal candidate GoF patterns

No one of the 23 patterns is sufficient on its own. The most useful combination is Composite, Visitor, Strategy, Chain of Responsibility, Adapter, Facade, and Builder.

| Pattern | Type | Use in this solution |
|---|---|---|
| Composite | Structural | Model services and their contained resources and access edges |
| Visitor | Behavioral | Traverse architecture nodes and apply independent analysis rules |
| Strategy | Behavioral | Select source-specific scanning algorithms |
| Chain of Responsibility | Behavioral | Process evidence in a controlled sequence |
| Adapter | Structural | Convert external scanner/tool formats into the analyzer model |
| Facade | Structural | Provide one simple API for CI and local runs |
| Builder | Creational | Construct findings and reports with consistent required fields |

The roles of each principal pattern are described below.

### 5.1 Composite

The architecture can be represented as:

```text
System
├── Service A
│   ├── Owned resources
│   ├── Configuration
│   └── Data access edges
├── Service B
│   ├── Owned resources
│   └── Data access edges
└── External resources
```

A suitable abstraction may be:

```java
interface ArchitectureNode {
    void accept(ArchitectureVisitor visitor);
}

final class SystemNode implements ArchitectureNode {
    private final List<ArchitectureNode> children;

    public List<ArchitectureNode> children() {
        return children;
    }

    @Override
    public void accept(ArchitectureVisitor visitor) {
        visitor.visit(this);
        for (ArchitectureNode child : children) {
            child.accept(visitor);
        }
    }
}
```

Composite is useful for representing both individual nodes and groups. The model may contain services, databases, schemas, tables, access edges, and evidence. It should not be allowed to become too generic; typed nodes are easier to validate.

### 5.2 Visitor

A Visitor can apply analysis algorithms without mixing every rule into the node classes. Examples include:

- ownership resolution
- cross-service access detection
- exception matching
- confidence calculation
- report generation

The interfaces should remain narrow enough that each visitor has a clear responsibility.

```java
interface ArchitectureVisitor {
    void visit(ServiceNode service);
    void visit(DatabaseNode database);
    void visit(SchemaNode schema);
    void visit(DataAccessEdge edge);
}
```

The `accept` implementation should dispatch to the correct visitor method.

### 5.3 Strategy

Different evidence sources require different algorithms:

| Evidence source | Strategy |
|---|---|
| Spring configuration | Resolve datasource URLs and environment references |
| JPA source | Parse annotations and repository mappings |
| JDBC source | Extract DataSource and SQL usage |
| Database catalog | Inspect objects and ownership |
| Runtime audit/APM | Correlate identities and statements |
| Infrastructure | Correlate deployment, secrets, and data resources |

Common interface:

```java
enum EvidenceSource {
    SPRING_CONFIGURATION,
    JAVA_PERSISTENCE,
    DATABASE_CATALOG,
    RUNTIME,
    INFRASTRUCTURE
}

interface EvidenceDetector {
    boolean supports(EvidenceSource source);
    List<DataAccessEvidence> detect(ScanTarget target);
}
```

The parser for YAML and properties should not contain the JPA AST and database-catalog logic. Separate strategies keep evidence handling testable.

### 5.4 Chain of Responsibility

A scan should proceed in a repeatable sequence:

```text
Normalize evidence
    -> Resolve services
    -> Resolve datasource targets
    -> Resolve database/schema/table ownership
    -> Correlate access operations
    -> Match policy exceptions
    -> Calculate confidence
    -> Produce findings
```

A handler can pass the context to the next handler or stop when the evidence is insufficient. Terminating should be explicit rather than silently dropping an item.

```java
abstract class AnalysisHandler {
    private AnalysisHandler next;

    AnalysisHandler next(AnalysisHandler next) {
        this.next = next;
        return next;
    }

    final void handle(AnalysisContext context) {
        if (!process(context) && next != null) {
            next.handle(context);
        }
    }

    protected abstract boolean process(AnalysisContext context);
}
```

An implementation should distinguish “handled,” “pass to next,” and “needs human review.”

### 5.5 Adapter

Tools and data sources commonly return different formats. An adapter can convert those formats into:

- `ServiceDescriptor`
- `DataStoreDescriptor`
- `DataAccessEvidence`
- `OwnershipDescriptor`

This avoids spreading parser-specific types through the analysis pipeline.

### 5.6 Facade

A facade gives CI and local tools one entry point:

```java
public final class DatabasePerServiceAnalyzer {
    public AnalysisReport analyze(ScanRequest request) {
        throw new UnsupportedOperationException("Implemented by the analysis pipeline");
    }
}
```

The facade should coordinate detectors and visitors but should not contain all detector logic.

### 5.7 Builder

A finding is more useful if it has consistent evidence fields:

```java
Finding finding = Finding.builder()
    .sourceService("order-service")
    .ownerService("inventory-service")
    .target("inventory.customers")
    .operation(Operation.WRITE)
    .confidence(Confidence.HIGH)
    .addEvidence("src/main/.../OrderRepository.java")
    .addEvidence("runtime-audit:database-session")
    .status(FindingStatus.DEFINITE)
    .build();
```

The builder can enforce required fields and prevent incomplete findings.

## 6. Remaining GoF patterns and their possible roles

The following notes explain whether and how the other patterns may contribute. Their use should be justified rather than forced.

### Creational patterns

#### Abstract Factory

Useful for creating source families when a scan target (for example Maven/Java or JavaScript service) requires a coordinated set of parsers and adapters.

#### Factory Method

Useful when detector creation depends on evidence source or repository type. It can be simpler than a large conditional.

#### Prototype

May be useful for copying preconfigured scan profiles or templates. This is unlikely to be central unless profiles contain many nested objects that require safe duplication.

#### Singleton

Usually inappropriate for mutable shared analyzer state. It can be useful for truly immutable policy catalogs, but dependency injection and explicit configuration are normally safer.

### Structural patterns

#### Adapter

As described above, a strong fit.

#### Bridge

Could separate analysis abstraction from report/evidence representation if many combinations are required. It is probably too complex for a small analyzer.

#### Decorator

Can add cross-cutting behaviors such as caching or redaction around an evidence detector. It should be used sparingly.

#### Facade

As described above, a strong fit.

#### Flyweight

May optimize repeated representations of database/schema/table names or source locations in very large graphs. It should not be introduced for a small system.

#### Proxy

Can protect or lazily access database catalog, repository, or remote evidence services. It can also enforce authorization or caching. It is not needed for the core violation calculation.

### Behavioral patterns

#### Iterator

Useful for traversing service trees or evidence collections, especially if traversal and reporting need a uniform API. Composite and Visitor may already provide enough structure.

#### Mediator

Could coordinate a complex scan console or distributed scan. It is not a natural fit for the core pipeline, and direct, explicit pipeline steps are easier to understand.

#### Memento

Useful for saving/restoring intermediate scan state for long-running or resumable scans.

#### Observer

Useful for progress, warnings, completion, and UI/CI notifications. The observers should not alter the core analysis decision.

#### State

Useful for a scan lifecycle such as discovered, collecting, correlating, reviewed, or archived.

#### Template Method

Useful if detectors share a fixed sequence but vary in collection/parsing steps. Strategy or smaller pipeline steps are usually more flexible.

#### Chain of Responsibility

As described above, a strong fit.

#### Command

Useful if CI jobs, scheduled scans, local scans, and user-triggered rescans are represented as executable operations.

#### Strategy

As described above, a strong fit.

#### Visitor

As described above, a strong fit.

## 7. Suggested internal model

The model should avoid using a database string alone as ownership proof.

```java
record ServiceDescriptor(
    String id,
    String name,
    String repository,
    String deploymentId
) {}

enum Operation {
    READ,
    WRITE,
    ADMIN
}

record DataStoreTarget(
    String database,
    String schema,
    String table
) {}

enum EvidenceSource {
    SPRING_CONFIGURATION,
    JAVA_PERSISTENCE,
    DATABASE_CATALOG,
    RUNTIME,
    INFRASTRUCTURE
}

record DataAccessEvidence(
    String sourceService,
    DataStoreTarget target,
    Operation operation,
    String evidenceLocation,
    EvidenceSource source
) {}

enum Confidence {
    HIGH,
    MEDIUM,
    LOW
}

enum FindingStatus {
    DEFINITE,
    LIKELY,
    NEEDS_REVIEW
}

record Finding(
    String sourceService,
    String ownerService,
    DataStoreTarget target,
    Operation operation,
    Confidence confidence,
    FindingStatus status,
    List<String> evidence
) {}
```

The exact types can be adapted to Java 17 or the project’s conventions. The key requirement is preserving evidence, operation, target, source, and confidence.

## 8. Core analysis flow

The following flow illustrates the intended analyzer behavior.

```java
public final class DatabasePerServiceAnalyzer {
    private final List<EvidenceDetector> detectors;
    private final OwnershipResolver ownershipResolver;
    private final PolicyRegistry policyRegistry;

    public DatabasePerServiceAnalyzer(
        List<EvidenceDetector> detectors,
        OwnershipResolver ownershipResolver,
        PolicyRegistry policyRegistry
    ) {
        this.detectors = List.copyOf(detectors);
        this.ownershipResolver = ownershipResolver;
        this.policyRegistry = policyRegistry;
    }

    public List<Finding> analyze(ScanTarget target) {
        List<DataAccessEvidence> evidence = new ArrayList<>();

        for (EvidenceDetector detector : detectors) {
            evidence.addAll(detector.detect(target));
        }

        List<Finding> findings = new ArrayList<>();

        for (DataAccessEvidence access : evidence) {
            String owner = ownershipResolver.ownerOf(access.target());

            if (owner == null || owner.equals(access.sourceService())) {
                continue;
            }

            if (policyRegistry.isApprovedException(access, owner)) {
                continue;
            }

            findings.add(
                new Finding(
                    access.sourceService(),
                    owner,
                    access.target(),
                    access.operation(),
                    Confidence.MEDIUM,
                    FindingStatus.LIKELY,
                    List.of(access.evidenceLocation())
                )
            );
        }

        return findings;
    }
}
```

This is intentionally not a complete implementation. Ownership resolution, evidence correlation, and confidence calculation are policy-sensitive and should be isolated rather than embedded in this loop.

## 9. Evidence correlation and confidence

A finding should be derived from correlated evidence rather than a single textual match.

Examples:

| Evidence | Expected confidence |
|---|---|
| Spring/JPA/JDBC evidence plus resolved ownership and runtime audit | High |
| Source evidence plus resolved ownership | Medium to high |
| Runtime audit plus known application identity | High |
| Shared cluster or server only | Low to medium |
| SQL text with no resolved schema or runtime execution | Low to medium |
| HTTP call only | Not sufficient for a database-ownership finding |

Possible confidence rules:

- **High:** multiple independent sources identify the source service and target; target ownership is established.
- **Medium:** static evidence or runtime evidence is strong, but one element is missing or profile-dependent.
- **Low:** only infrastructure/deployment or textual evidence exists.
- **Needs review:** conflict exists, ownership is unresolved, or an exception is ambiguous.

Conflicts should be retained. For example, source code may refer to a schema that runtime never observes, or runtime may use a test schema with a production table name.

## 10. Candidate finding states

A binary “violation/not violation” output can hide uncertainty. A useful report can contain:

| State | Meaning |
|---|---|
| Definite violation | Independent evidence establishes cross-owner access |
| Likely violation | Strong evidence, but ownership/profile/runtime detail needs confirmation |
| Needs review | Evidence or policy is ambiguous |
| Approved exception | Cross-owner access matches an approved policy exception |
| Not observed | No evidence found, not proof of compliance |

The “not observed” state is important. It should not be reported as “compliant” unless the available evidence coverage is sufficient.

## 11. Example Spring Boot investigation

Suppose the system contains:

- `order-service`
- `inventory-service`
- an `inventory` PostgreSQL database
- an `orders` PostgreSQL database

The following may indicate investigation paths:

1. `order-service` configuration references `inventory-db`.
2. `inventory-db` contains an `inventory` schema.
3. `inventory-service` is listed as the owner of that schema.
4. `order-service` contains native SQL referencing `inventory.customers`.
5. Database audit logs show `order-service` writes to `inventory.customers`.

This may produce a definite violation if service identity, ownership, target, and operation are corroborated.

If only `order-service` contains a commented SQL fragment in an unused test utility, the finding should not become definite. If only both services deploy to the same database cluster but use separate databases/schemas, the result may not be a violation under the stated policy.

## 12. Suggested report structure

A normal report for a scan can contain:

1. Scope and environment
2. Policy and exceptions
3. Evidence sources scanned
4. Ownership inventory
5. Definite violations
6. Likely violations
7. Items needing review
8. Approved exceptions
9. Coverage limitations
10. Raw evidence references

Each finding should include:

- source service
- target database/schema/table
- target owner
- operation
- confidence
- evidence locations
- environment/profile
- matching or missing exception
- timestamp or scan version

## 13. Pattern selection process

The selection of patterns can be assessed with a small checklist:

1. Does the problem require a hierarchy or whole/part structure? Consider Composite.
2. Must operations be performed on an object structure with varying node types? Consider Visitor.
3. Must the algorithm vary by evidence source or policy? Consider Strategy.
4. Must processing steps be ordered or dynamic? Consider Chain of Responsibility.
5. Must external formats be translated? Consider Adapter.
6. Is a simple entry point needed over multiple collaborators? Consider Facade.
7. Must complex reports/findings be constructed safely? Consider Builder.

The following can be the initial architecture:

```text
Facade
  -> Scan pipeline
       -> Evidence source Adapters
       -> Detector Strategies
       -> Chain of Responsibility
       -> Composite architecture model
       -> Visitors
       -> Builder
       -> Report
```

Patterns should not be retained merely because they appear in the 23-pattern list. For example, Singleton is often the least suitable choice for mutable analyzer state.

## 14. Important implementation concerns

- Normalize and preserve evidence URLs and names rather than discarding profile-specific values.
- Separate ownership resolution from service identification.
- Keep policy exceptions in one governed registry.
- Use dependency injection for scanners and analyzers.
- Avoid `Singleton` mutable global state.
- Do not infer a violation from the database server alone.
- Use AST/parser evidence where SQL or persistence mappings are complex.
- Mark stale or conflicting ownership data for review.
- Keep source locations and raw evidence in the report.
- Separate local/test/prod environments.
- Add coverage information so “no finding” cannot be misread as “compliant.”

## 15. Validation approach

The analyzer should be tested with small fixtures representing known cases:

| Fixture | Expected result |
|---|---|
| Service A owns and accesses its own schema | No violation |
| Service A reads Service B's schema | Violation or read-policy violation |
| Service A writes Service B's table | Definite violation |
| Both services access separate schemas on one server | No schema-level violation |
| Approved CDC access | Approved exception |
| Migration job with a bounded policy | Approved temporary exception or needs review |
| Ambiguous ownership | Needs review |
| Test profile references a localhost database | Environment-specific handling |
| Dynamic SQL | Unresolved or needs source/runtime corroboration |

The tests should verify:

- target resolution
- owner resolution
- operation classification
- exception matching
- confidence/status
- evidence preservation
- environment/profile handling

## 16. Operational use

The analyzer can be executed in several ways:

- developer/local scan
- CI pull-request scan
- scheduled estate scan
- release scan
- database-catalog snapshot scan
- runtime-audit import

CI should avoid failing a build only for low-confidence findings unless policy requires it. A reasonable policy may:

- fail on definite cross-owner writes;
- warn on definite cross-owner reads;
- create review tasks for unresolved ownership;
- report low-confidence items separately;
- require explicit exception approval.

The policy should be discussed and agreed with architecture and platform owners.

## 17. Limitations

Static analysis cannot prove all runtime behavior. Runtime analysis cannot prove dormant behavior. Database metadata cannot explain application ownership in every organization. Source decompilation and dynamic SQL introduce uncertainty.

The solution should therefore produce an evidence-based assessment rather than a claim that every service has been conclusively classified. “Not observed” is not the same as “compliant,” and “shared database server” is not the same as “shared data ownership.”

## 18. Recommended starting point

A practical first implementation would be:

1. A Composite model for services, data stores, schemas, tables, and access edges.
2. Adapters for Spring configuration and database metadata.
3. Strategies for properties/YAML, JPA, JDBC, and runtime evidence.
4. A Chain of Responsibility for normalize/resolve/correlate/policy/confidence steps.
5. Visitors for ownership and policy checks.
6. A Builder for findings.
7. A Facade for a simple scan API.

This supplies a manageable core that can be tested incrementally. Command can be added for executable scan operations, Observer for notifications, and Memento/State if resumable or lifecycle-aware scans are required.

The central answer is that the correct GoF structure helps collect and reason over evidence, but it does not replace the ownership, policy, and evidence correlation that determine which microservices are violating database-per-service. 
