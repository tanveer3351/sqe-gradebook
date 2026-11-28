import gradebook.Ranking;
import gradebook.Roster;
import gradebook.Student;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TestRanking {

    @Test
    void testRankStudentsEmptyRoster() {
        Roster roster = new Roster();

        assertEquals(List.of(), Ranking.rankStudents(roster));
    }

    @Test
    void testRankStudentsSingleStudent() {
        Roster roster = new Roster();
        Student ali = new Student("Ali", "001");
        ali.addScore(80);
        roster.addStudent(ali);

        assertEquals(List.of(ali), Ranking.rankStudents(roster));
    }

    @Test
    void testRankStudentsSortedByAverageDescending() {
        Roster roster = new Roster();
        Student low = new Student("Low", "001");
        low.addScore(50);
        Student high = new Student("High", "002");
        high.addScore(95);
        Student mid = new Student("Mid", "003");
        mid.addScore(75);
        roster.addStudent(low);
        roster.addStudent(high);
        roster.addStudent(mid);

        assertEquals(List.of(high, mid, low), Ranking.rankStudents(roster));
    }
}
