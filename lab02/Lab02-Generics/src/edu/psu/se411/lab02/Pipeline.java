package edu.psu.se411.lab02;

import java.util.ArrayList;
import java.util.List;

/** A chain of steps that turns an input of type T into an output of type R. A pipeline never changes. */
public class Pipeline<T, R> {

    private final Transformer<T, R> work;

    private Pipeline(Transformer<T, R> work) {
        this.work = work;
    }

    /** Returns an empty pipeline: the output is the same as the input. */
    public static <T> Pipeline<T, T> start() {
        return new Pipeline<>(input -> input);
    }

    /** Returns a new pipeline that runs this one first, and then the next step. */
    public <S> Pipeline<T, S> then(Transformer<? super R, ? extends S> next) {
        return new Pipeline<>(input -> next.transform(work.transform(input)));
    }

    /** Runs all the steps on one input. */
    public R execute(T input) {
        return work.transform(input);
    }

    /** Runs all the steps on every input, in order. */
    public List<R> executeAll(List<? extends T> inputs) {
        List<R> results = new ArrayList<>();
        for (T input : inputs) {
            results.add(execute(input));
        }
        return results;
    }
}
