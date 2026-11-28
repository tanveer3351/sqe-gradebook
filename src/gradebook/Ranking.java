package gradebook;

import java.util.ArrayList;
import java.util.List;

public class Ranking {

    /*
     * Returns the students of the roster as a new list.
     * The roster's own list is never modified.
     */
    public static List<Student> rankStudents(Roster roster) {
        return new ArrayList<>(roster.getStudents());
    }
}
