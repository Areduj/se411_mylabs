# Lab 02 - Answers

## In the lab

**Part 1.** Which line fails, and is it at compile time or at run time?

- My prediction: The line with `(String) grade.get()` fails at run time, because the box holds a number.
- What happened: The line `String second = (String) grade.get();` fails at run time. The program prints `Name: Sara` first. Then it stops with a `ClassCastException`, because the box holds an Integer (87), not a String. The compiler does not see the problem, because `get()` returns `Object`. After I changed `Box` to `Box<T>`, Java reports the mistake at compile time: `Integer cannot be converted to String`.

**Part 3.** What does the compiler say when `max` has no bound, and why?

It says `cannot find symbol: method compareTo(T)`. Without a bound, `T` can be any type, so Java only knows that it is an `Object`. `Object` has no `compareTo`. With `T extends Comparable<T>`, Java knows that every item has `compareTo`.

**Part 4.** Why does Java refuse to pass a `List<Integer>` to `sum(List<Number>)`?

- My prediction: Yes, I can pass it, because Integer is a subclass of Number.
- After the experiment: The compiler says `List<Integer> cannot be converted to List<Number>`. An Integer is a Number, but a `List<Integer>` is not a `List<Number>`. My prediction was wrong. If Java allowed the call, the line `numbers.add(3.14);` would put a Double in a list of Integers. Later, reading that item as an Integer would crash the program. I changed the parameter to `List<? extends Number>`, and now all the checks pass. With this parameter, `numbers.add(3.14);` does not compile: `double cannot be converted to CAP#1`. Java does not know the exact type of the list, so we can read from it but not add to it.

## At home

**Q1.** Compiler message for the wrongly ordered pipeline, and what it means:

I tried `start.then(s -> s.length()).then(s -> s.trim())`. The message is `cannot find symbol: method trim(), location: variable s of type Integer`. After `length()`, the value is an Integer. `trim()` works only on a String. So the compiler finds the wrong order before the program runs.

**Q2.** Why does `then` need its own type parameter `S`? Why is `R` not enough?

`R` is the output type of the current pipeline. The next step can give a different type, and we call it `S`. For example, the pipeline gives a String and the next step gives an Integer. The result is a `Pipeline<T, S>`. With only `R`, every step would have to keep the same type.

**Q3.** What would go wrong if `then` changed the current pipeline and returned `this`?

Two pipelines made from the same base would share the same steps. In the check, `doubled` and `text` both start from `base`. Adding a step to one would change the other and `base` too. The type would also be wrong: `this` is a `Pipeline<T, R>`, but we need a `Pipeline<T, S>`.

**Q4.** The `List<Transformer<?, ?>>` design: where is a cast needed, and what is lost?

A cast is needed in `execute`. Each step must be cast to `Transformer<Object, Object>` before we call it, and the last value must be cast to `R`. We lose type safety: the compiler cannot check that the output of one step fits the input of the next step. It gives only an `unchecked cast` warning, and a mistake can become a `ClassCastException` at run time.
