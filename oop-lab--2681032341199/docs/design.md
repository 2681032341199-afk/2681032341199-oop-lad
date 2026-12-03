# Class Diagram - Greeter

```mermaid
classDiagram
    class Greeter {
        -String name
        -String language
        +Greeter(name: String, language: String)
        +greet() String
        +greetTo(other: String) String
        +greetByTime(hour: int) String
        +getName() String
    }
```