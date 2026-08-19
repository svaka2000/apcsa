# AP Computer Science A

Samarth Vaka — coursework, notes, labs, and FRQ practice for AP CSA.
Course site: [Open Coding Society](https://pages.opencodingsociety.com/)

Java 17 · everything here compiles with `javac`, no build tool required.

---

## Course framework (2025–26 CED)

College Board rebuilt AP CSA for the 2025–26 school year: **4 units instead of 10.**
Inheritance is gone as a standalone unit; text-file I/O and working with data sets are new.

| Unit | Topic | Exam weight | Notes | Code |
|---|---|---|---|---|
| 1 | Using Objects and Methods | 15–25% | [notes](notes/unit-01-using-objects-and-methods.md) | [`src/unit01`](src/unit01) |
| 2 | Selection and Iteration | 25–35% | [notes](notes/unit-02-selection-and-iteration.md) | [`src/unit02`](src/unit02) |
| 3 | Class Creation | 10–18% | [notes](notes/unit-03-class-creation.md) | [`src/unit03`](src/unit03) |
| 4 | Data Collections | 30–40% | [notes](notes/unit-04-data-collections.md) | [`src/unit04`](src/unit04) |

Unit 4 is the heaviest single unit on the exam — arrays, 2D arrays, ArrayList,
searching/sorting, recursion tracing, and the new file/data-set topics all live there.

## Exam format

- **Section I** — 40 multiple choice, 90 min, 50% of score
- **Section II** — 4 free response, 90 min, 50% of score

The four FRQs map to: methods & control structures, class design, array/ArrayList,
and 2D array. Practice for each lives in [`frq/`](frq).

---

## Repo layout

```
src/         Java by unit — one folder per unit, package-free so javac just works
notes/       Per-unit notes: syntax, gotchas, things I got wrong
labs/        In-class labs and assignments
frq/         Free-response practice, one folder per FRQ type
projects/    Bigger builds that don't belong to a single unit
```

## Running code

```bash
# compile one file
javac src/unit01/Hello.java

# run it (class files land next to the source)
java -cp src/unit01 Hello
```

To compile everything at once:

```bash
find src -name "*.java" -print0 | xargs -0 javac -d out
```

CI compiles every `.java` file in the repo on each push — see
[`.github/workflows/build.yml`](.github/workflows/build.yml). A red check means
something in here doesn't compile.

---

## Progress

| Unit | Notes | Code | Labs | FRQ practice |
|---|---|---|---|---|
| 1 — Using Objects and Methods | ⬜ | ⬜ | ⬜ | ⬜ |
| 2 — Selection and Iteration | ⬜ | ⬜ | ⬜ | ⬜ |
| 3 — Class Creation | ⬜ | ⬜ | ⬜ | ⬜ |
| 4 — Data Collections | ⬜ | ⬜ | ⬜ | ⬜ |

## Coursework log

Assignments are tracked as [Issues](../../issues). Week 0 (CS Pathway feedback)
uses the **Course feedback** issue template.
