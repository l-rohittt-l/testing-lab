# Day 03 - Implementation Notes

## Module: OOPS / Inheritance

## Topics Covered
- Class and Objects
- Variable types: instance, static, local
- Encapsulation: getters and setters
- Inheritance: single, multilevel, hierarchical
- Method overriding, super keyword
- Abstract Class and abstract methods
- Interface, default and static methods (Java 8)
- Packages and access modifiers
- Introduction to Lambda Expressions

## Steps Followed
1. Studied class and object creation — defined `Animal` class with private fields, constructor, getters/setters demonstrating encapsulation.
2. Explored all three variable types: instance variables (per object, on heap), static variables (shared across class, in method area), and local variables (in method scope, on stack, no defaults).
3. Implemented single inheritance: `Dog extends Animal`; multilevel: `GuideDog extends Dog extends Animal`; hierarchical: `Dog` and `Cat` both extend `Animal`.
4. Practised method overriding with `@Override`, used `super()` to call parent constructor, and verified `toString()` chaining.
5. Created an abstract `Shape` class with abstract methods `area()`, `perimeter()`, `shapeName()` — confirmed abstract class cannot be instantiated directly.
6. Implemented concrete subclasses `Circle`, `Rectangle`, `Triangle` extending `Shape` — observed runtime polymorphism via Shape[] array.
7. Defined interfaces (`Flyable`, `Swimmable`, `Printable`) — demonstrated a class implementing multiple interfaces simultaneously.
8. Used Java 8 interface enhancements: `default` method (with body, inherited by implementing class) and `static` method (called on interface name).
9. Created a `@FunctionalInterface` (`MathOperation`) and replaced anonymous class with lambda expressions — `(a, b) -> a + b`.
10. Studied packages and access modifiers: `private` (class only), default (package), `protected` (package + subclass), `public` (everywhere).

## Output / Results
- `VariableTypesDemo.java` → objectCount incremented to 3 across all instances; local `bonus` variable invisible outside constructor; summary table of variable types printed
- `InheritanceDemo.java` → "Buddy says: Woof!", "Max is guiding Alice", `guide instanceof Dog: true`, `cat instanceof Dog: false`
- `AbstractClassDemo.java` → Circle area=153.94, Rectangle area=24.00, Triangle area=6.00; `new Shape(...)` confirmed as compile error
- `InterfaceDemo.java` → Duck implements Flyable+Swimmable+Printable; lambda `power(2,8)=256`; names sorted alphabetically via lambda Comparator

## Key Learnings
- An abstract class can have constructors and concrete methods — it just cannot be instantiated directly. Use it when subclasses share common fields or behaviour.
- A class can implement multiple interfaces but extend only one class — interfaces are Java's solution to multiple inheritance.
- Java 8 `default` methods in interfaces allow adding new functionality without breaking existing implementations.
- A lambda is simply a concise implementation of a `@FunctionalInterface` — it eliminates boilerplate anonymous class syntax.
- `private` fields with public getters/setters (encapsulation) protect data integrity — e.g., the `setAge()` method rejects negative values.
