package gradebook;

import java.util.ArrayList;
import java.util.List;

public class Ranking {

    /*
     * Returns the students of the roster as a new list.
     * The roster's own list is never modified.
     * Students are sorted by average score, highest first.
     */
    public static List<Student> rankStudents(Roster roster) {

        GradeBook gradeBook = new GradeBook();
        List<Student> ranked = new ArrayList<>(roster.getStudents());

        ranked.sort((a, b) -> Double.compare(
                gradeBook.avgScores(b),
                gradeBook.avgScores(a)));

        return ranked;
    }
}
