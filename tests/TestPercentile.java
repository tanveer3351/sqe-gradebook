import gradebook.Percentile;
import gradebook.Roster;
import gradebook.Student;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TestPercentile {

    private Student studentWith(String name, String rollNo, double... scores) {
        Student student = new Student(name, rollNo);
        for (double score : scores) {
            student.addScore(score);
        }
        return student;
    }

    @Test
    void testLowestStudentIsZeroPercentile() {
        Roster roster = new Roster();
        Student low = studentWith("Low", "001", 40);
        Student high = studentWith("High", "002", 90);
        roster.addStudent(low);
        roster.addStudent(high);

        assertEquals(0.0, Percentile.percentile(low, roster), 0.001);
    }

    @Test
    void testHighestStudentIs100thPercentile() {
        Roster roster = new Roster();
        Student low = studentWith("Low", "001", 40);
        Student high = studentWith("High", "002", 90);
        roster.addStudent(low);
        roster.addStudent(high);

        assertEquals(100.0, Percentile.percentile(high, roster), 0.001);
    }

    @Test
    void testSingleStudentRosterIs100thPercentile() {
        Roster roster = new Roster();
        Student only = studentWith("Only", "001", 70);
        roster.addStudent(only);

        assertEquals(100.0, Percentile.percentile(only, roster), 0.001);
    }

    @Test
    void testEmptyRosterThrowsException() {
        Student student = studentWith("Ali", "001", 70);

        assertThrows(IllegalArgumentException.class,
                () -> Percentile.percentile(student, new Roster()));
    }

    @Test
    void testStudentNotInRosterThrowsException() {
        Roster roster = new Roster();
        roster.addStudent(studentWith("Ali", "001", 70));
        Student stranger = studentWith("Zed", "999", 50);

        assertThrows(IllegalArgumentException.class,
                () -> Percentile.percentile(stranger, roster));
    }
}
