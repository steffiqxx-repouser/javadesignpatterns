# Building Builder Example

This standalone example applies the GoF **Builder** pattern to a complex building project.

The known design and land area are supplied to a `BuildingDirector`, while the `BuildingBuilder` allows construction decisions such as cement, bricks, schedule, and later extensions to be supplied or replaced incrementally. The demo starts with Portland cement, replaces that choice with Portland pozzolana cement at runtime, and later adds an extension.

## Run

```bash
cd BuildingBuilderExample
mvn compile
java -cp target/classes com.example.pattern.BuildingBuilderDemo
```

## Pattern rationale

Builder fits because the requested object is complex and assembled step by step. The design and land constraints are known, but several product parts and future expansions remain undecided.

- `BuildingDirector` defines a repeatable initial configuration.
- `BuildingBuilder` assembles and mutates construction choices.
- `Building` is the resulting immutable product representation.
- `CementType` represents selectable cement categories.

Bridge is useful when an abstraction and implementation hierarchy must vary independently. Strategy is useful when interchangeable algorithms are selected at runtime. Abstract Factory is useful for choosing families of compatible products. None represents this incremental complex-object assembly as directly as Builder.
