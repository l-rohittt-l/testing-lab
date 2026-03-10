# Day 01 - Implementation Notes

## Module: Java Fundamentals

## Topics Covered
- Installation of JDK and configuring PATH, CLASSPATH
- JVM Architecture
- Writing and executing first Java program
- Java Keywords, Command line Arguments, Garbage Collection
- Datatypes, Operators, Control flow Statements
- Arrays, String, StringBuffer, StringBuilder classes

## Steps Followed
1. Downloaded and installed JDK 17 from Oracle. Set `JAVA_HOME` environment variable to the JDK installation path.
2. Added `%JAVA_HOME%\bin` to the system `PATH`. Verified setup by running `java -version` and `javac -version` in the terminal.
3. Studied JVM Architecture: role of ClassLoader, Heap, Stack, Method Area, and Execution Engine (Interpreter + JIT).
4. Wrote and executed `HelloWorld.java` — compiled with `javac HelloWorld.java`, ran with `java HelloWorld`.
5. Explored all 8 primitive data types, arithmetic/comparison operators, and type casting (widening and narrowing).
6. Practised control flow: `if-else`, `switch`, `for`, `while`, `do-while`, `break`, and `continue`.
7. Worked with 1D and 2D arrays — declaration, initialisation, traversal, and sum calculation.
8. Explored Java Keywords: `static`, `final`, `this`, `null`, `instanceof`, `return`, `break`, `continue`, and `args[]` for command-line arguments.
9. Studied `String` (immutable), `StringBuffer` (thread-safe, mutable), and `StringBuilder` (fast, mutable). Practised: `length`, `charAt`, `substring`, `replace`, `split`, `append`, `reverse`.
10. Understood Garbage Collection: objects on the heap are collected when unreachable. `System.gc()` is a suggestion, not a guarantee.

## Output / Results
- `java -version` → JDK 17 confirmed installed
- `HelloWorld.java` compiled and printed: `Hello, Wipro Training!`
- `DataTypesDemo.java` → printed all 8 primitive types, arithmetic results, type cast output, array sum = 150
- `JavaKeywordsDemo.java` → demonstrated `static`, `final`, `this`, `null`, `instanceof`, `break`, `continue`, `return`
- `StringDemo.java` → confirmed String immutability; StringBuffer reverse output: `dlroW ,olleH`
- `GarbageCollectionDemo.java` → `finalize()` printed for objects that lost all references

## Key Learnings
- Java source (`.java`) is compiled to bytecode (`.class`) by `javac`. The JVM then executes it — making Java platform-independent ("Write Once, Run Anywhere").
- `PATH` tells the OS where to find `java`/`javac` executables; `CLASSPATH` tells the JVM where to find `.class` files.
- `String` is immutable — every modification creates a new object. Use `StringBuilder` for repeated concatenation inside loops to avoid memory waste.
- Java's Garbage Collector manages heap memory automatically — no manual `free()` needed, unlike C/C++.
