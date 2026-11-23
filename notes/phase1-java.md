# Phase 1 · Java OOP

## Week 1

### Methods I rewrote
- `square(int x)` returns x multiplied by itself, as an int.
- `isEven(int n)` returns true when n is divisible by 2, false otherwise.
- `bigger(int a, int b)` returns the larger of a and b; when both are equal it returns b, which holds the same value.

### What I got wrong
- I said `n % 2` would "become" boolean. It does not: `n % 2` is an int, only `n % 2 == 0` is a boolean.

### Words to remember
- parameter = the variable declared in the signature (`int n`)
- argument = the value given at the call site (`isEven(10)`)

## Week 2

### Classes and objects
- `Student` is a type; `s1` is a variable of that type; `new Student()` creates the object that `s1` points to.
- The class name is not the file name. They match only because a `public` class must live in a file of the same name.
- `Student.java` holds the blueprint and has no `main`, so the program is started from `Lesson5Class.java`.
- `isPass()` takes no parameter because it is not `static`: in `s1.isPass()`, `score` means `s1`'s own field, written in full as `this.score`.
- Rule: if the data already lives inside the object, omit `static` and call `object.method()`. If the data must come from outside, use `static` and take a parameter.
- `addBonus(int points)` changes the object's own `score`. If the parameter were named `score`, it would shadow the field and the object would never change.

### What I got wrong
- I tested even numbers with `n / 2 == 0`. Division is not remainder. `10 / 2` is 5, so 10 was reported as odd. The correct test is `n % 2 == 0`.
- I said `void` means a method cannot affect anything outside. `void` only means "returns no value"; a method can still change the array it was given.
- I answered that `fill(int[] a)` with `a[0] = 99` leaves the caller's array at `1` because the method is `void`. It prints `99`: the variable holds the array's address, and that address is what gets copied.
- I said `numbers.length` and `s.length()` are the same kind of thing. `length` is a field, `length()` is a method. Element access is `numbers[1]` and `s.charAt(1)`; `numbers.length(1)` does not compile.
- I read `n * 2` as squaring, so I answered `twice(twice(3))` as 81. It is 3 -> 6 -> 12, evaluated inside out. In Java `^` is XOR, and powers need `Math.pow`.
- I said changing the return type to `double` alone turns `5 / 2` into 2.5. The division happens first and stays int; the double must appear before the `/`.

### Words to remember
- class = blueprint; object = one instance created with `new`
- field = the data a type owns; method = what the type can do
- `static` = belongs to the class, no object needed
- `this` = the object that the method was called on
- shadowing = a parameter hiding a field that has the same name
- pass-by-value = Java always copies. For an object the copy is the address, so the two variables share one object.