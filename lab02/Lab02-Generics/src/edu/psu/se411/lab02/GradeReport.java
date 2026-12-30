package edu.psu.se411.lab02;

/** Builds a pipeline that turns a line like "sara , 87" into "SARA: B". */
public class GradeReport {

    private GradeReport() {
    }

    public static Pipeline<String, String> build() {
        return Pipeline.<String>start()
                .then(new ParseLine())
                .then(pair -> pair.withSecond(letter(pair.getSecond())))
                .then(pair -> pair.getFirst().toUpperCase() + ": " + pair.getSecond());
    }

    private static String letter(int grade) {
        if (grade >= 90) {
            return "A";
        }
        if (grade >= 80) {
            return "B";
        }
        if (grade >= 70) {
            return "C";
        }
        if (grade >= 60) {
            return "D";
        }
        return "F";
    }
}
