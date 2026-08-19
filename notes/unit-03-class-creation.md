# Unit 3 — Class Creation

**Exam weight: 10–18%**

Smallest unit by weight, but it's a guaranteed FRQ. FRQ #2 is class design.

> **Note:** inheritance is no longer a standalone unit in the 2025–26 CED.
> Confirm with your teacher how much (if any) inheritance is still in scope here.

## Topics

- [ ] Anatomy of a class — instance variables, constructors, methods
- [ ] Constructors, including overloaded ones
- [ ] Documentation with comments; preconditions and postconditions
- [ ] Accessor (getter) methods
- [ ] Mutator (setter) methods
- [ ] Writing methods — parameters, return types
- [ ] `static` variables and methods
- [ ] Scope and access — `public` vs `private`, local vs instance
- [ ] The `this` reference

## Gotchas

**Instance variables are `private`; methods that outsiders call are `public`.**
The FRQ rubric awards points for this. Make it a reflex.

**Instance variables get default values, local variables do not.**
An uninitialized instance `int` is `0` and a `String` is `null`. An uninitialized
*local* variable is a compile error.

**`static` belongs to the class, not the instance.** One copy shared by every
object. A `static` method cannot touch instance variables — there's no `this`.

**`this.x = x` is how you handle a shadowed parameter.** When the constructor
parameter has the same name as the instance variable, plain `x = x` assigns the
parameter to itself and silently does nothing.

**Constructors have no return type.** Writing `public void Dog()` makes it a
regular method named `Dog`, not a constructor. The compiler won't complain.

## Things I got wrong

<!-- Log mistakes here. -->
