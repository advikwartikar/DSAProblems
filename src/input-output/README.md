# Input Output

Solutions for the 9 Input Output problems in the
[Java Programming guide](https://www.geeksforgeeks.org/explore/java-programming).

## 1. Start Coding

[Problem](https://www.geeksforgeeks.org/problems/start-coding-1/1) |
[Solution](StartCoding.java)

Print the fixed message `Hello World`.

- **Approach:** Use `System.out.println` to write the message followed by a newline.
- **Why it works:** The required output is constant, so no input or transformation is needed.
- **Complexity:** O(1) time and O(1) extra space.

## 2. Learn to Comment

[Problem](https://www.geeksforgeeks.org/problems/learn-to-comment/1) |
[Solution](LearnToComment.java)

Read three integers and print only the first and third values.

- **Approach:** Read `a`, `b`, and `c`, print `a`, leave the line that prints `b` commented out, then print `c`.
- **Why it works:** A Java comment is ignored by the compiler, so the `b` output is excluded without deleting the line.
- **Complexity:** O(1) time and O(1) extra space.

## 3. Print With Space

[Problem](https://www.geeksforgeeks.org/problems/print-with-space/1) |
[Solution](PrintWithSpace.java)

Read two strings and print them on one line separated by a single space.

- **Approach:** Read both strings with `Scanner.next()`, concatenate them with `" "`, and print the result.
- **Why it works:** `next()` reads one whitespace-separated string, while the explicit separator produces exactly one space.
- **Complexity:** O(L) time and O(L) extra space, where `L` is the total string length.

## 4. Print with Quotes

[Problem](https://www.geeksforgeeks.org/problems/print-geeksforgeeks-with-quotes--141631/1) |
[Solution](PrintWithQuotes.java)

Print the fixed string `GeeksForGeeks` enclosed in double quotes.

- **Approach:** Use escaped double quotes (`\"`) inside a Java string literal.
- **Why it works:** `\"` represents a double-quote character, allowing the output to contain quotes without ending the string literal.
- **Complexity:** O(1) time and O(1) extra space.

## 5. Print With Separator

[Problem](https://www.geeksforgeeks.org/problems/print-with-separator/1) |
[Solution](PrintWithSeparator.java)

Read two strings and a separator, then print the strings with the separator between them.

- **Approach:** Read all three tokens with `Scanner.next()` and concatenate `s1`, `separator`, and `s2`.
- **Why it works:** String concatenation preserves the input strings and inserts the requested separator exactly once.
- **Complexity:** O(L) time and O(L) extra space, where `L` is the total input length.

## 6. Print with New Line

[Problem](https://www.geeksforgeeks.org/problems/the-new-line/1) |
[Solution](PrintWithNewLine.java)

Print the words `Geeks`, `for`, and `Geeks` on separate lines.

- **Approach:** Call `System.out.println` once for each word.
- **Why it works:** Each call writes one line and automatically adds a newline.
- **Complexity:** O(1) time and O(1) extra space.

## 7. Taking Input

[Problem](https://www.geeksforgeeks.org/problems/taking-input/1) |
[Solution](TakingInput.java)

Read a line containing a string, an integer, and a floating-point value, then print the string, integer, and floor of the float.

- **Approach:** Read the string with `nextLine()`, read the integer with `nextInt()`, read the float with `nextFloat()`, and apply `Math.floor`.
- **Why it works:** `nextLine()` preserves spaces in the string; `Math.floor` rounds a non-negative float down to its integer floor.
- **Complexity:** O(L) time and O(L) extra space for the input string, where `L` is its length.

## 8. Input Line

[Problem](https://www.geeksforgeeks.org/problems/input-a-line/1) |
[Solution](InputLine.java)

Read an entire line containing multiple words and print it unchanged.

- **Approach:** Use `Scanner.nextLine()` to read until the newline, then print the returned string.
- **Why it works:** `nextLine()` includes internal spaces, unlike `next()`, which reads only one token.
- **Complexity:** O(L) time and O(L) extra space, where `L` is the line length.

## 9. Input Boolean Value

[Problem](https://www.geeksforgeeks.org/problems/input-boolean-value/1) |
[Solution](InputBooleanValue.java)

Read a boolean and print `1` for `true` or `0` for `false`.

- **Approach:** Read with `Scanner.nextBoolean()` and use a ternary expression to select `1` or `0`.
- **Why it works:** A boolean has exactly two values, so the ternary expression covers both required outputs.
- **Complexity:** O(1) time and O(1) extra space.

## Progress

- [x] Complete all 9 problems
- [ ] Review solutions for edge cases
- [ ] Revisit difficult problems without notes
