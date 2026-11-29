package gradebook;

import java.util.List;

public class Percentile {

    private static final double FULL_PERCENT = 100.0;

    /**
     * Returns the percentile rank of a student within a roster.
     *
     * <p>The rank is the share of the <em>other</em> students whose average
     * is strictly lower than the given student's average, as a value from
     * 0 to 100. The lowest student is at 0, the highest is at 100, and a
     * student alone in the roster is at 100.
     *
     * @param student the student to rank; must be in the roster
     * @param roster  the roster to compare against; must not be empty
     * @return the percentile rank, from 0.0 to 100.0
     * @throws IllegalArgumentException if an argument is null, the roster is
     *                                  empty or the student is not in it
     */
    public static double percentile(Student student, Roster roster) {

        if (student == null || roster == null
                || roster.getStudents().isEmpty()) {
            throw new IllegalArgumentException(
                    "Student and a non-empty roster are required");
        }

        List<Student> students = roster.getStudents();

        if (!students.contains(student)) {
            throw new IllegalArgumentException(
                    "Student is not in the roster");
        }

        int totalStudents = students.size();

        if (totalStudents == 1) {
            return FULL_PERCENT;
        }

        GradeBook gradeBook = new GradeBook();
        double studentAverage = gradeBook.avgScores(student);
        int studentsBelow = 0;

        for (Student other : students) {
            if (gradeBook.avgScores(other) < studentAverage) {
                studentsBelow++;
            }
        }

        return (double) studentsBelow / (totalStudents - 1) * FULL_PERCENT;
    }
}
