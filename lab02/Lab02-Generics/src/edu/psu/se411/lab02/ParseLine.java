package edu.psu.se411.lab02;

/** Step 1 of the grade report: turns " sara , 87 " into the pair ("sara", 87). */
public class ParseLine implements Transformer<String, Pair<String, Integer>> {

    @Override
    public Pair<String, Integer> transform(String line) {
        String[] parts = line.split(",");
        return Pair.of(parts[0].trim(), Integer.parseInt(parts[1].trim()));
    }
}
