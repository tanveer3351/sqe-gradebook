import gradebook.Ranking;
import gradebook.Roster;
import gradebook.Student;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TestRanking {

    /*
     * Builds a student with the given scores.
     */
    private Student studentWith(String name, String rollNo, double... scores) {
        Student student = new Student(name, rollNo);
        for (double score : scores) {
            student.addScore(score);
        }
        return student;
    }

    @Test
    void testRankStudentsEmptyRoster() {
        Roster roster = new Roster();

        assertEquals(List.of(), Ranking.rankStudents(roster));
    }

    @Test
    void testRankStudentsSingleStudent() {
        Roster roster = new Roster();
        Student ali = studentWith("Ali", "001", 80);
        roster.addStudent(ali);

        assertEquals(List.of(ali), Ranking.rankStudents(roster));
    }

    @Test
    void testRankStudentsSortedByAverageDescending() {
        Roster roster = new Roster();
        Student low = studentWith("Low", "001", 50);
        Student high = studentWith("High", "002", 95);
        Student mid = studentWith("Mid", "003", 75);
        roster.addStudent(low);
        roster.addStudent(high);
        roster.addStudent(mid);

        assertEquals(List.of(high, mid, low), Ranking.rankStudents(roster));
    }

    @Test
    void testRankStudentsTieBrokenAlphabeticallyByName() {
        Roster roster = new Roster();
        Student sara = studentWith("Sara", "001", 80, 90);
        Student ali = studentWith("Ali", "002", 85, 85);
        roster.addStudent(sara);
        roster.addStudent(ali);

        assertEquals(List.of(ali, sara), Ranking.rankStudents(roster));
    }

    @Test
    void testRankStudentsTieBreakIgnoresNameCase() {
        Roster roster = new Roster();
        Student zara = studentWith("Zara", "001", 80);
        Student adnan = studentWith("adnan", "002", 80);
        roster.addStudent(zara);
        roster.addStudent(adnan);

        assertEquals(List.of(adnan, zara), Ranking.rankStudents(roster));
    }
}
