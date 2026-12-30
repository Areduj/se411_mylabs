package edu.psu.se411.lab02;

/** Holds two values that can have different types. A pair never changes. */
public class Pair<A, B> {

    private final A first;
    private final B second;

    public Pair(A first, B second) {
        this.first = first;
        this.second = second;
    }

    public static <A, B> Pair<A, B> of(A first, B second) {
        return new Pair<>(first, second);
    }

    public A getFirst() {
        return first;
    }

    public B getSecond() {
        return second;
    }

    /** Returns a new pair with the two values exchanged. */
    public Pair<B, A> swap() {
        return new Pair<>(second, first);
    }

    /** Returns a new pair with the same first value and a new second value. */
    public <C> Pair<A, C> withSecond(C newSecond) {
        return new Pair<>(first, newSecond);
    }
}
