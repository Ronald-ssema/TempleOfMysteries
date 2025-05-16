import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PuzzleTest {

    @Test
    void testPuzzleSolvesCorrectly() {
        Puzzle puzzle = new Puzzle("What is 2+2?", "4");
        assertFalse(puzzle.isSolved());
        puzzle.attempt("4");
        assertTrue(puzzle.isSolved());
    }

    @Test
    void testPuzzleNotSolvedOnWrongAnswer() {
        Puzzle puzzle = new Puzzle("What is 2+2?", "4");
        puzzle.attempt("3");
        assertFalse(puzzle.isSolved());
    }
}
