# Unit 4 — Data Collections

**Exam weight: 30–40% — the heaviest unit on the exam.**

Two of the four FRQs come from here (array/ArrayList, and 2D array).

## Topics

- [ ] Arrays — declaration, creation, `length`
- [ ] Array traversal — standard `for` and enhanced `for` (for-each)
- [ ] Array algorithms — min/max, sum, count, reverse, shift
- [ ] 2D arrays — declaration, creation, row-major traversal
- [ ] 2D array algorithms
- [ ] `ArrayList` — `add`, `get`, `set`, `remove`, `size`
- [ ] `ArrayList` traversal and algorithms
- [ ] Searching — linear search, binary search
- [ ] Sorting — selection sort, insertion sort *(confirm merge sort is in scope)*
- [ ] Reading text files with `File` and `Scanner`  ← **new for 2025–26**
- [ ] Working with data sets  ← **new for 2025–26**
- [ ] Recursion tracing  ← **new for 2025–26**

## Gotchas

**Arrays use `.length`, Strings use `.length()`, ArrayList uses `.size()`.**
Three collections, three different spellings. Guaranteed exam bait.

**Enhanced `for` cannot modify the array.** The loop variable is a *copy*.
`for (int x : arr) { x = 0; }` changes nothing. Use an indexed loop to write.

**Removing from an ArrayList inside a forward loop skips elements.**
`remove(i)` shifts everything left, and then `i++` steps past the shifted element.
Either loop backward, or don't increment when you remove.

**`ArrayList` holds objects, not primitives.** `ArrayList<int>` doesn't compile —
it's `ArrayList<Integer>`. Autoboxing hides this until it doesn't.

**2D arrays are row-major:** `arr[row][col]`. Row count is `arr.length`;
column count of a row is `arr[row].length`. Rows can have different lengths.

**Binary search requires a sorted array.** On unsorted data it returns garbage,
not an error.

**Recursion tracing:** find the base case first, then work backward. Write out
each call's arguments on paper — don't try to hold the stack in your head.

## Things I got wrong

<!-- Log mistakes here. -->
