package util;

/*
 * GradeCalculator.java
 * Utility class that maps a percentage score to a letter grade.
 * Grading scale follows RTU guidelines as per the project PRD.
 *
 * This is a stateless utility class; it should never be instantiated.
 */
public class GradeCalculator {

    private GradeCalculator() {
        // private constructor - utility class, no instances needed
    }

    /*
     * Returns the grade string for a given percentage.
     *
     * Grading scale:
     *   90 and above  -> A+ (Outstanding)
     *   75 to 89      -> A  (Excellent)
     *   60 to 74      -> B  (Good)
     *   50 to 59      -> C  (Average)
     *   40 to 49      -> D  (Pass)
     *   Below 40      -> F  (Fail)
     */
    public static String getGrade(double percentage) {
        if (percentage >= 90) {
            return "A+ (Outstanding)";
        } else if (percentage >= 75) {
            return "A  (Excellent)";
        } else if (percentage >= 60) {
            return "B  (Good)";
        } else if (percentage >= 50) {
            return "C  (Average)";
        } else if (percentage >= 40) {
            return "D  (Pass)";
        } else {
            return "F  (Fail)";
        }
    }
}
