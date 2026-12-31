# Day 41 — JS Language Basics: 15 Puzzles

1. `console.log(1 + "2" + 3);`  
   **Output:** `"123"` — `+` with a string triggers string concatenation left-to-right.
2. `console.log(1 + 2 + "3");`  
   **Output:** `"33"` — `1 + 2` evaluates to `3`, then `3 + "3"` becomes `"33"`.
3. `console.log("5" - 2);`  
   **Output:** `3` — `-` coerces `"5"` to number `5`.
4. `console.log(true + false);`  
   **Output:** `1` — `true` coerces to `1`, `false` to `0`.
5. `console.log([] == ![]);`  
   **Output:** `true` — `![]` is `false` (`0`), `[]` coerces to `""` (`0`), `0 == 0`.
6. `console.log(null == undefined, null === undefined);`  
   **Output:** `true false` — loose equality treats `null` and `undefined` as equal; strict equality checks type.
7. `console.log(typeof NaN);`  
   **Output:** `"number"` — `NaN` is a special numeric value.
8. `console.log(a); var a = 10;`  
   **Output:** `undefined` — `var` declaration is hoisted, initialization is not.
9. `console.log(b); let b = 10;`  
   **Output:** `ReferenceError` — `let` is hoisted into the Temporal Dead Zone (TDZ) until initialized.
10. `sayHi(); function sayHi() { console.log("Hi"); }`  
    **Output:** `"Hi"` — function declarations are hoisted with their body.
11. `greet(); var greet = () => console.log("Hello");`  
    **Output:** `TypeError: greet is not a function` — `var greet` is hoisted as `undefined`.
12. `for (var i = 0; i < 3; i++) { setTimeout(() => console.log(i), 0); }`  
    **Output:** `3 3 3` — `var` is function-scoped, so all callbacks share the same `i`.
13. `for (let i = 0; i < 3; i++) { setTimeout(() => console.log(i), 0); }`  
    **Output:** `0 1 2` — `let` creates a fresh block-scoped binding per iteration.
14. `function outer() { let x = 1; return () => ++x; } const fn = outer(); console.log(fn(), fn());`  
    **Output:** `2 3` — the inner arrow function closes over `x`.
15. `console.log([1, 2] + [3, 4]);`  
    **Output:** `"1,23,4"` — arrays coerce to `"1,2"` and `"3,4"`, then concatenate.
