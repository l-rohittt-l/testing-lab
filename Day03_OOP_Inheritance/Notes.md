# Day 03 - Packages & Access Modifiers

## Packages

A **package** is a namespace that groups related classes and interfaces together.
It prevents naming conflicts and controls access.

### Declaring a Package
```java
// First line of the file (before imports and class declaration)
package com.wipro.training;

public class MyClass { }
```

### Package Naming Convention
- All lowercase, using reverse domain name
- Example: `com.wipro.selenium`, `org.testng`, `java.util`

### Import Statement
```java
// Import a specific class
import java.util.ArrayList;

// Import all classes from a package (wildcard — avoid in production)
import java.util.*;

// Static import — import a static member directly
import static java.lang.Math.PI;
import static java.lang.Math.sqrt;
```

### Package Structure (Maven project)
```
src/
└── main/
    └── java/
        └── com/
            └── wipro/
                ├── model/
                │   └── Employee.java       → package com.wipro.model
                ├── service/
                │   └── EmployeeService.java → package com.wipro.service
                └── util/
                    └── DatabaseUtil.java   → package com.wipro.util
```

---

## Access Modifiers

Control **who can access** a class, field, method, or constructor.

| Modifier | Same Class | Same Package | Subclass | Anywhere |
|---|:---:|:---:|:---:|:---:|
| `private`   | ✅ | ❌ | ❌ | ❌ |
| _(default)_ | ✅ | ✅ | ❌ | ❌ |
| `protected` | ✅ | ✅ | ✅ | ❌ |
| `public`    | ✅ | ✅ | ✅ | ✅ |

### Example
```java
public class Employee {
    public    String name;      // accessible everywhere
    protected int    salary;    // accessible in package + subclasses
    String          dept;       // package-private (default)
    private  String password;   // only inside Employee class

    private String getPassword() { return password; }  // private method
    public  String getName()     { return name; }      // public getter
}
```

### Best Practice — Encapsulation
Always declare fields as `private` and expose them via `public` getters/setters:
```java
public class Student {
    private String name;   // hidden from outside

    public String getName()          { return name; }
    public void   setName(String n)  { this.name = n; }
}
```

---

## Abstract Class vs Interface — Quick Comparison

| Feature | Abstract Class | Interface |
|---|---|---|
| Keyword | `abstract class` | `interface` |
| Methods | Abstract + concrete | Abstract + default + static (Java 8+) |
| Variables | Any type | `public static final` only |
| Constructor | Yes | No |
| Inheritance | `extends` (single) | `implements` (multiple) |
| Use when | Shared base with state | Define a contract / capability |

### When to use which?
- Use **abstract class** when subclasses share common state (fields) and behaviour.
- Use **interface** when you want to define a capability that unrelated classes can share (e.g., `Comparable`, `Runnable`, `Serializable`).

---

## Lambda Quick Reference (Java 8)

```java
// Functional Interface (1 abstract method)
@FunctionalInterface
interface Greeting { void greet(String name); }

// Anonymous class (old way)
Greeting g1 = new Greeting() {
    public void greet(String name) { System.out.println("Hello " + name); }
};

// Lambda (new way)
Greeting g2 = name -> System.out.println("Hello " + name);
g2.greet("Alice");

// Common lambda patterns:
() -> System.out.println("no args")
x  -> x * x                            // one arg, expression body
(x, y) -> x + y                        // two args
(x, y) -> { int r = x + y; return r; } // block body
```
