# gof-design-structure-example

Complete Gang of Four (GoF) design pattern examples in Java + Spring Boot, now configured as a Gradle project.

## What is included

`GoFPatternShowcase` implements all 23 GoF patterns with executable examples:

1. Singleton
2. Factory Method
3. Abstract Factory
4. Builder
5. Prototype
6. Adapter
7. Bridge
8. Composite
9. Decorator
10. Facade
11. Flyweight
12. Proxy
13. Chain of Responsibility
14. Command
15. Interpreter
16. Iterator
17. Mediator
18. Memento
19. Observer
20. State
21. Strategy
22. Template Method
23. Visitor

## Run all examples

```bash
./gradlew test
./gradlew bootRun --args='--spring.main.web-application-type=none'
```

Or run the dedicated demo launcher class:

- `com.gof.design.gof.AllDesignPatternsApplication`

## Project stack

- Java toolchain: 25
- Spring Boot: 4.2.0
- Build tool: Gradle
