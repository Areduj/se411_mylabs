package edu.psu.se411.lab02;

import java.util.List;
import java.util.NoSuchElementException;

public class Stats {

    /** Returns the largest item, or throws NoSuchElementException if the list is empty. */
    public static <T extends Comparable<T>> T max(List<T> items) {
        if (items.isEmpty()) {
            throw new NoSuchElementException("the list is empty");
        }
        T largest = items.get(0);
        for (T item : items) {
            if (item.compareTo(largest) > 0) {
                largest = item;
            }
        }
        return largest;
    }

    /** Adds the numbers of any list whose items are numbers. */
    public static double sum(List<? extends Number> numbers) {
        double total = 0;
        for (Number n : numbers) {
            total += n.doubleValue();
        }
        return total;
    }
}
