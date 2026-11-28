package gradebook;

public class Percentile {

    public static double percentile(Student s, Roster r) {
        if (s == null || r == null || r.getStudents().isEmpty()) {
            throw new IllegalArgumentException(
                    "Student and a non-empty roster are required");
        }
        if (!r.getStudents().contains(s)) {
            throw new IllegalArgumentException(
                    "Student is not in the roster");
        }
        int n = r.getStudents().size();
        if (n == 1) {
            return 100.0;
        }
        GradeBook g = new GradeBook();
        int c = 0;
        for (Student x : r.getStudents()) {
            if (g.avgScores(x) < g.avgScores(s)) {
                c++;
            }
        }
        return (double) c / (n - 1) * 100;
    }
}
