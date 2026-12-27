# Railway Track Builder Example

This standalone example uses the GoF **Builder** pattern for a complex railway-track project.

Indian Railways has supplied a target length of 1750.27 km and materials, but the prompt does not supply:

- origin;
- destination; or
- route design/survey.

The Builder therefore does not guess or invent those details. `build()` rejects incomplete input and reports the missing project requirements.

## Pattern rationale

Builder fits because a railway-track project is assembled in steps and cannot be represented safely until mandatory components are supplied. The Director records the supplied data (length and materials), while the Builder can later receive authoritative origin, destination, and route-design inputs.

This should be distinguished from:

- Factory Method/Abstract Factory: those select or create product families, not the step-by-step assembly of a complex project.
- Strategy: useful for interchangeable construction or routing algorithms, not the missing project specification itself.
- State: useful after a project workflow has defined states, but it does not solve the absent route/design inputs.

## Run

```bash
cd RailwayTrackBuilderExample
mvn compile
java -cp target/classes com.example.pattern.RailwayTrackDemo
```

The demo is expected to exit successfully while reporting that final construction cannot proceed because origin, destination, and route design are missing.
