import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

public class ConnectFourTesting {
    @Test
    @DisplayName("Small Connect Four Game")
    public void firstCaseTest() {
        AbstractStrategyGame g = new ConnectFour();
        assertEquals(ConnectFour.PLAYER_1, g.getNextPlayer(), "Player 1 not next after construction");
        assertEquals(ConnectFour.GAME_NOT_OVER, g.getWinner(), 
                "Winner incorrectly declared after construction");
        assertFalse(g.isGameOver(), "Game over immediately after construction");

        g.makeMove(new Scanner("p\n0"));
        assertEquals(ConnectFour.PLAYER_2, g.getNextPlayer(), 
                "Player 2 is not the next player after single move");
        assertEquals(ConnectFour.GAME_NOT_OVER, g.getWinner(), 
                "Winner incorrectly delcared after a single move");
        assertFalse(g.isGameOver(), "Game over immediately after construction");

    }

    @Test
    @DisplayName("Larger Connect Four Game")
    public void secondTestCase() {
        AbstractStrategyGame g = new ConnectFour();
        g.makeMove(new Scanner("p\n0"));
        g.makeMove(new Scanner("p\n1"));
        g.makeMove(new Scanner("p\n0"));
        g.makeMove(new Scanner("p\n1"));
        g.makeMove(new Scanner("p\n0"));
        g.makeMove(new Scanner("p\n1"));
        g.makeMove(new Scanner("p\n0"));
        assertEquals(ConnectFour.PLAYER_1, g.getWinner(), "Player 1 should have won but didn't");
    }

    @Test
    @DisplayName("Illegal Move Connect Four Game")
    public void thridTestCase() {
        AbstractStrategyGame g = new ConnectFour();
        
        int moves = 6;
        for (int i = 0; i < moves; i++) {
            g.makeMove(new Scanner("p\n0"));
        }

        assertThrows(IllegalArgumentException.class, () ->{
            g.makeMove(new Scanner("p\n0"));
        }, "IllegalArgumentException not thrown for illegal move");
    }

    @Test
    @DisplayName("Removing peices Connect Four")
    public void foruthTestCase() {
        ConnectFour g = new ConnectFour();
        g.makeMove(new Scanner("p\n3"));
        g.makeMove(new Scanner("p\n3"));
        g.makeMove(new Scanner("p\n3"));

        assertThrows(IllegalArgumentException.class, () ->{
            g.makeMove(new Scanner("r\n3"));
        }, "IllegalArgumentException not thrown for illegal move");

        g.makeMove(new Scanner("p\n3"));
        g.makeMove(new Scanner("r\n3"));

        String[][] testBoard = g.getBoard();
        assertEquals("O", testBoard[5][3]);
    }

    @Test
    @DisplayName("Horizontal Wins Connect Four")
    public void fifthTestCase() {
        AbstractStrategyGame g = new ConnectFour();

        g.makeMove(new Scanner("p\n0"));
        g.makeMove(new Scanner("p\n6"));
        g.makeMove(new Scanner("p\n1"));
        g.makeMove(new Scanner("p\n6"));
        g.makeMove(new Scanner("p\n2"));
        g.makeMove(new Scanner("p\n6"));
        g.makeMove(new Scanner("p\n3"));

        assertEquals(ConnectFour.PLAYER_1, g.getWinner(), "Player 1 should have won");
    }
}
