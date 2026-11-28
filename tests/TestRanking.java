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
}
