# Day 01 - Java Setup & Fundamentals Notes

## 1. JDK vs JRE vs JVM

```
┌─────────────────────────────────────────┐
│                  JDK                    │  ← Development Kit (write + compile + run)
│  ┌───────────────────────────────────┐  │
│  │              JRE                  │  │  ← Runtime Environment (run only)
│  │  ┌─────────────────────────────┐  │  │
│  │  │           JVM               │  │  │  ← Virtual Machine (executes bytecode)
│  │  └─────────────────────────────┘  │  │
│  │  + Java Class Libraries           │  │
│  └───────────────────────────────────┘  │
│  + Compiler (javac), Debugger, Tools    │
└─────────────────────────────────────────┘
```

| Term | Full Form | Purpose |
|---|---|---|
| JDK | Java Development Kit | Write, compile, and run Java programs |
| JRE | Java Runtime Environment | Run Java programs only (no compiler) |
| JVM | Java Virtual Machine | Executes Java bytecode on any OS |

---

## 2. JVM Architecture

```
  Your .java file
       │
       ▼
  [ javac compiler ]
       │
       ▼
  .class file (bytecode)
       │
       ▼
┌──────────────────────────────────┐
│              JVM                 │
│                                  │
│  ┌─────────────────────────────┐ │
│  │       Class Loader          │ │  ← Loads .class files into memory
│  └────────────┬────────────────┘ │
│               ▼                  │
│  ┌─────────────────────────────┐ │
│  │      Runtime Memory Areas   │ │
│  │  ┌──────────┐ ┌──────────┐  │ │
│  │  │  Heap    │ │  Stack   │  │ │  ← Heap: objects | Stack: method calls
│  │  └──────────┘ └──────────┘  │ │
│  │  ┌──────────┐ ┌──────────┐  │ │
│  │  │  Method  │ │   PC     │  │ │  ← Method Area: class metadata
│  │  │  Area    │ │ Register │  │ │
│  │  └──────────┘ └──────────┘  │ │
│  └─────────────────────────────┘ │
│               ▼                  │
│  ┌─────────────────────────────┐ │
│  │    Execution Engine         │ │
│  │  Interpreter + JIT Compiler │ │  ← JIT: compiles hot bytecode to native
│  └─────────────────────────────┘ │
└──────────────────────────────────┘
```

### Key JVM Memory Areas
| Area | Stores |
|---|---|
| Heap | All objects and instance variables |
| Stack | Method call frames, local variables |
| Method Area | Class structure, static variables, method bytecode |
| PC Register | Address of current instruction per thread |

---

## 3. JDK Installation & PATH/CLASSPATH Setup

### Step 1 – Download JDK
- Go to: https://www.oracle.com/java/technologies/downloads/
- Download JDK 17 or 21 (LTS recommended)
- Install to default path e.g. `C:\Program Files\Java\jdk-17`

### Step 2 – Set JAVA_HOME
```
Windows:
  System Properties → Environment Variables → New System Variable
  Variable name : JAVA_HOME
  Variable value: C:\Program Files\Java\jdk-17
```

### Step 3 – Add to PATH
```
  Edit the 'Path' system variable → New → %JAVA_HOME%\bin
```

### Step 4 – Set CLASSPATH (optional for modern Java)
```
  Variable name : CLASSPATH
  Variable value: .;%JAVA_HOME%\lib
```

### Step 5 – Verify installation
```bash
java -version
javac -version
```

### PATH vs CLASSPATH
| Variable | Purpose |
|---|---|
| PATH | Tells OS where to find executables (`javac`, `java`) |
| CLASSPATH | Tells JVM where to find compiled `.class` files |

---

## 4. Writing and Running a Java Program

```bash
# 1. Write code in HelloWorld.java

# 2. Compile
javac HelloWorld.java       # produces HelloWorld.class

# 3. Run
java HelloWorld             # JVM loads and executes HelloWorld.class

# 4. Run with command-line arguments
java HelloWorld Alice 25
```

### Program Structure
```java
// Package declaration (optional)
package com.wipro;

// Import statements (optional)
import java.util.Scanner;

// Class definition (must match filename)
public class HelloWorld {

    // main method – entry point of every Java program
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
```

---

## 5. Java Keywords (reserved words)
Java has **50+ reserved keywords** that cannot be used as identifiers.

| Category           | Keywords                                           |
|--------------------|----------------------------------------------------|
| Data types         | `byte` `short` `int` `long` `float` `double` `char` `boolean`|
| Control flow       | `if` `else` `switch` `case` `default` `for` `while` `do` `break` `continue` `return`|
| OOP                | `class` `interface` `extends` `implements` `new` `this` `super` `abstract` `final`|
| Access modifiers   | `public` `private` `protected`                      |
| Exception handling | `try` `catch` `finally` `throw` `throws`            | 
| Concurrency        | `synchronized` `volatile`                           |
| Others             | `static` `void` `import` `package` `null` `true` `false` `instanceof` |

---

## 6. Garbage Collection

- Java manages memory automatically — no manual `free()` or `delete`.
- The **Garbage Collector (GC)** runs in the background and removes objects that have no references.
- Objects live on the **Heap**; when no variable points to an object, it becomes eligible for GC.

```java
String s = new String("hello");  // object created on heap
s = null;                         // no reference → eligible for GC
System.gc();                      // suggest GC run (not guaranteed)
```

### GC Generations (HotSpot JVM)
```
Heap
├── Young Generation  ← new objects created here
│   ├── Eden Space
│   └── Survivor Spaces (S0, S1)
└── Old Generation    ← objects that survived multiple GC cycles
```
