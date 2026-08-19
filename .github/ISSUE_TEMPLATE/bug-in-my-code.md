---
name: Bug in my code
about: Something in this repo doesn't work — track the debug
title: 'Bug: <short description>'
labels: bug
---

**File:** <path/to/File.java>
**Unit:** <1–4>

## What happens
<Actual behavior, plus the exact error or stack trace.>

```
<paste error here>
```

## What should happen
<Expected behavior.>

## Repro
```bash
javac src/unitXX/File.java && java -cp src/unitXX File
```

## Root cause
<Fill in once found — this is the part worth remembering.>
