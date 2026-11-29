package gradebook;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Ranking {

    /*
     * Returns the students of the roster as a new list.
     * The roster's own list is never modified.
     * Students are sorted by average score, highest first.
     * Students with equal averages are ordered by name, ignoring case.
     */
    public static List<Student> rankStudents(Roster roster) {

        List<Student> ranked = new ArrayList<>(roster.getStudents());

        ranked.sort(rankingOrder(new GradeBook()));

        return ranked;
    }

    /*
     * Highest average first, then name (ignoring upper/lower case)
     * as the tie-breaker.
     */
    private static Comparator<Student> rankingOrder(GradeBook gradeBook) {

        return Comparator
                .comparingDouble(
                        (Student student) -> gradeBook.avgScores(student))
                .reversed()
                .thenComparing(Student::getName, String.CASE_INSENSITIVE_ORDER);
    }
}
