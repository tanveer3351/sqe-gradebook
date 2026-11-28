package gradebook;

public class Percentile {

    public static double percentile(Student s, Roster r) {
        GradeBook g = new GradeBook();
        int c = 0;
        for (Student x : r.getStudents()) {
            if (g.avgScores(x) < g.avgScores(s)) {
                c++;
            }
        }
        return (double) c / (r.getStudents().size() - 1) * 100;
    }
}
