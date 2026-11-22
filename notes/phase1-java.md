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