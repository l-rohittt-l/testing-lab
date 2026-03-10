# Day 02 - Implementation Notes

## Module: Java Fundamentals

## Topics Covered
- Control flow: if-else, switch, for, while, do-while
- Array operations: declaration, initialization, traversal
- String methods: length, charAt, substring, indexOf, replace, split
- StringBuffer vs StringBuilder: mutable string operations

## Steps Followed
1. Practised all operator categories: arithmetic (`+`, `-`, `*`, `/`, `%`), pre/post increment (`++`/`--`), relational (`>`, `<`, `==`, `!=`), logical (`&&`, `||`, `!`), and ternary (`? :`).
2. Explored bitwise operators (`&`, `|`, `^`, `~`) and shift operators (`<<`, `>>`, `>>>`) with binary examples.
3. Used compound assignment operators (`+=`, `-=`, `*=`, `/=`, `%=`) and understood operator precedence with vs without parentheses.
4. Practised all control flow constructs: `if-else if-else`, `switch` with fall-through, `for`, `while`, `do-while`, `break`, and `continue`.
5. Worked with 1D arrays — sorting with `Arrays.sort()`, finding min/max, computing average with enhanced for loop.
6. Worked with 2D arrays (matrix) — nested loop traversal and formatted printing with `printf`.
7. Practised deep String API: `charAt`, `indexOf`, `lastIndexOf`, `compareTo`, `startsWith`, `endsWith`, `isEmpty`, `isBlank`.
8. Used `String.valueOf()` to convert primitives to String, and `String.format()` to build formatted output tables.
9. Used `String.join()` for delimiter-separated concatenation and `toCharArray()` for character-level processing.
10. Confirmed String immutability: `concat()` and other methods return new objects; the original String is never modified.

## Output / Results
- `OperatorsDemo.java` → bitwise AND of 1010 & 1100 = 1000 (8); ternary grade for score=72 → "Fail"; precedence: `2 + 3 * 4 = 14` vs `(2+3)*4 = 20`
- `ControlFlowDemo.java` → marks=75 → "Grade: B"; powers of 2: 1 2 4 8 16 32; odd numbers 1-9 via continue
- `ArrayDemo.java` → sorted scores: [42, 61, 73, 85, 97]; average = 71; 3×3 matrix printed with printf formatting
- `StringPractice.java` → vowels in "Automation Testing" = 7; immutability confirmed — original unchanged after concat

## Key Learnings
- Integer division in Java truncates towards zero: `10 / 3 = 3`, not `3.33`. Use `double` or cast when decimal result is needed.
- Short-circuit evaluation: in `false && expr`, the right side is never evaluated — useful for null checks like `obj != null && obj.method()`.
- Bitwise operators work on individual bits; shift left (`<<`) doubles a number, shift right (`>>`) halves it — faster than multiplication/division by powers of 2.
- `String.format()` with `%-10s`, `%3d`, `%,.2f` gives precise control over output alignment and number formatting — essential for report generation.
- `compareTo()` returns 0 for equal strings, negative if the caller comes before the argument alphabetically — used for sorting strings.
