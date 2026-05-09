package ca.yorku.eecs3311.connect4.test;

import static org.junit.Assert.*;

import org.junit.Test;

import ca.yorku.eecs3311.connect4.model.ConnectFour;
import ca.yorku.eecs3311.connect4.model.ConnectFourBoard;

/**
 * Small starter test suite for the game model.
 */
public class ConnectFourTest {
    @Test
    public void testMoveAlternatesTurn() {
        ConnectFour game = new ConnectFour();
        assertEquals(ConnectFourBoard.P1, game.getWhosTurn());
        assertTrue(game.move(0));
        assertEquals(ConnectFourBoard.P2, game.getWhosTurn());
    }
    
    
    
    
    //these are the extra test cases i added
    
    @Test
    public void testResetClearsBoard() {
        ConnectFour game = new ConnectFour();
        game.move(0);
        game.move(1);
        game.reset();

        assertEquals(0, game.getNumMoves());
        assertEquals(ConnectFourBoard.P1, game.getWhosTurn());

        for (int r = 0; r < ConnectFourBoard.ROWS; r++) {
            for (int c = 0; c < ConnectFourBoard.COLS; c++) {
                assertEquals(ConnectFourBoard.EMPTY, game.getToken(r, c));
            }
        }
    }

    @Test
    public void testInvalidColumnMoveFails() {
        ConnectFour game = new ConnectFour();
        assertFalse(game.move(-1));
        assertFalse(game.move(ConnectFourBoard.COLS));
        assertEquals(0, game.getNumMoves());
    }

    @Test
    public void testFullColumnCannotBePlayed() {
        ConnectFour game = new ConnectFour();

        for (int i = 0; i < ConnectFourBoard.ROWS; i++) {
            assertTrue(game.move(0));
        }

        assertFalse(game.move(0));
    }

    @Test
    public void testVerticalWinEndsGame() {
        ConnectFour game = new ConnectFour();

        game.move(0); // X
        game.move(1); // O
        game.move(0); // X
        game.move(1); // O
        game.move(0); // X
        game.move(1); // O
        game.move(0); // X wins

        assertTrue(game.isGameOver());
        assertEquals(ConnectFourBoard.P1, game.getWinner());
    }
    
    
    @Test
    public void testUndoRedoUsingCommandManager() {
        ConnectFour game = new ConnectFour();
        ca.yorku.eecs3311.connect4.model.CommandManager manager =
            new ca.yorku.eecs3311.connect4.model.CommandManager();

        assertTrue(manager.execute(new ca.yorku.eecs3311.connect4.model.DropTokenCommand(game, 0)));
        assertEquals(ConnectFourBoard.P1, game.getToken(5, 0));

        assertTrue(manager.undo());
        assertEquals(ConnectFourBoard.EMPTY, game.getToken(5, 0));

        assertTrue(manager.redo());
        assertEquals(ConnectFourBoard.P1, game.getToken(5, 0));
    }

    @Test
    public void testSaveLoadRestoresGameState() {
        ConnectFour game = new ConnectFour();

        game.move(0); // X
        game.move(1); // O
        game.move(0); // X

        String fileName = "test_save_game.txt";

        assertTrue(game.saveToFile(fileName));

        ConnectFour loadedGame = new ConnectFour();
        assertTrue(loadedGame.loadFromFile(fileName));

        assertEquals(game.getWhosTurn(), loadedGame.getWhosTurn());
        assertEquals(game.getNumMoves(), loadedGame.getNumMoves());

        for (int r = 0; r < ConnectFourBoard.ROWS; r++) {
            for (int c = 0; c < ConnectFourBoard.COLS; c++) {
                assertEquals(game.getToken(r, c), loadedGame.getToken(r, c));
            }
        }

        new java.io.File(fileName).delete();
    }

    // TODO A2-23:
    // Add tests for reset, illegal move, game-over state, undo/redo, etc.
}
