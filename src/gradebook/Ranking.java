package gradebook;

import java.util.ArrayList;
import java.util.List;

public class Ranking {

    public static List<Student> rankStudents(Roster roster) {
        return new ArrayList<>(roster.getStudents());
    }
}
