# Unit 1 — Using Objects and Methods

**Exam weight: 15–25%**

The "use other people's classes" unit. You call methods on objects you didn't write.
Writing your own classes is Unit 3.

## Topics

- [ ] Algorithms, programming, and compilers — what `javac` actually does
- [ ] Variables and data types — `int`, `double`, `boolean`, `String`
- [ ] Expressions and output — `System.out.print` vs `println`
- [ ] Assignment statements and input (`Scanner`)
- [ ] Casting and range of values — `int` overflow, `(int)` truncation vs rounding
- [ ] Objects as instances of classes
- [ ] Creating and storing objects — `new`, constructors, reference variables
- [ ] Calling a void method
- [ ] Calling a void method with parameters
- [ ] Calling a non-void method — using the return value
- [ ] String manipulation — `length`, `substring`, `indexOf`, `equals`, `compareTo`
- [ ] The `Math` class — `abs`, `pow`, `sqrt`, `random`

## Gotchas

**Integer division truncates.** `7 / 2` is `3`, not `3.5`. To get a `double`,
one operand must be a `double`: `7.0 / 2` or `(double) 7 / 2`.

**`(int)` truncates toward zero, it does not round.** `(int) 3.9` is `3`.
`(int) -3.9` is `-3`. To round: `(int) (x + 0.5)` for positives, or `Math.round`.

**`int` overflow wraps silently.** Max `int` is 2,147,483,647. Add 1 and you get
the minimum `int`. No error, no warning — just a wrong answer.

**`substring(a, b)` includes `a`, excludes `b`.** So `"hello".substring(1, 3)` is `"el"`.
Length of the result is always `b - a`. One-arg `substring(a)` goes to the end.

**Never compare Strings with `==`.** `==` compares references, not contents.
Use `.equals()`. This bites on the exam constantly.

**`Math.random()` returns `[0.0, 1.0)`** — includes 0, excludes 1.
For an int in `[min, max]`: `(int) (Math.random() * (max - min + 1)) + min`.

## Things I got wrong

<!-- Log mistakes here as they happen. This section is the whole point of these notes. -->
