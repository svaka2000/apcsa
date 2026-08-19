# Unit 2 — Selection and Iteration

**Exam weight: 25–35%**

The biggest MCQ unit. Most "what does this print" questions live here.

## Topics

- [ ] Boolean expressions and relational operators
- [ ] `if` statements and control flow
- [ ] `if-else`
- [ ] `else if` chains
- [ ] Compound boolean expressions — `&&`, `||`, `!`
- [ ] Equivalent boolean expressions — De Morgan's laws
- [ ] Comparing objects — `equals` vs `==`, `null` checks
- [ ] `while` loops
- [ ] `for` loops
- [ ] Nested loops
- [ ] Informal code analysis — counting statement executions

## Gotchas

**Short-circuit evaluation.** `&&` stops if the left side is false; `||` stops if
the left side is true. This is how you guard a null check:
`if (s != null && s.length() > 0)` — reverse the order and it throws.

**De Morgan's laws.**
`!(a && b)` is `!a || !b` · `!(a || b)` is `!a && !b`
Negation flips the operator. Free points if you memorize it.

**Off-by-one in loops.** `for (int i = 0; i < n; i++)` runs `n` times.
`i <= n` runs `n + 1` times. For arrays, `<= length` is always an
`ArrayIndexOutOfBoundsException`.

**Nested loop execution counts.** Outer runs `m`, inner runs `n` → body runs
`m * n` times. Watch for inner loops whose bound depends on the outer variable —
`for (int j = 0; j < i; j++)` gives `0 + 1 + 2 + ... = n(n-1)/2`.

**A `while` loop with no change to the condition variable never ends.**
Trace at least two iterations by hand before you trust it.

## Things I got wrong

<!-- Log mistakes here. -->
