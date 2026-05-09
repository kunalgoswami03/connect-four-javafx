package ca.yorku.eecs3311.connect4.test;

import static org.junit.Assert.*;

import org.junit.Test;

import ca.yorku.eecs3311.connect4.model.ConnectFourBoard;

/**
 * Small starter test suite.
 *
 * TODO A2-22:
 * Add many more tests as you develop the assignment, especially for:
 * - horizontal / diagonal wins
 * - invalid moves
 * - full-column moves
 * - undo/redo
 * - save/load
 */
public class ConnectFourBoardTest {
    @Test
    public void testDropPlacesTokenAtBottom() {
        ConnectFourBoard board = new ConnectFourBoard();
        assertEquals(5, board.drop(0, ConnectFourBoard.P1));
        assertEquals(ConnectFourBoard.P1, board.get(5, 0));
    }

    @Test
    public void testVerticalWin() {
        ConnectFourBoard board = new ConnectFourBoard();
        for (int i = 0; i < 4; i++) board.drop(0, ConnectFourBoard.P1);
        assertTrue(board.hasWon(ConnectFourBoard.P1));
    }
        
        
        ///these are the extra test i added 
        /// 
        @Test
        public void testHorizontalWin() {
            ConnectFourBoard board = new ConnectFourBoard();
            board.drop(0, ConnectFourBoard.P1);
            board.drop(1, ConnectFourBoard.P1);
            board.drop(2, ConnectFourBoard.P1);
            board.drop(3, ConnectFourBoard.P1);

            assertTrue(board.hasWon(ConnectFourBoard.P1));
        }

        @Test
        public void testColumnHasSpaceInitially() {
            ConnectFourBoard board = new ConnectFourBoard();
            assertTrue(board.columnHasSpace(0));
        }

        @Test
        public void testLandingRowChangesAfterDrop() {
            ConnectFourBoard board = new ConnectFourBoard();
            assertEquals(5, board.landingRow(0));
            board.drop(0, ConnectFourBoard.P1);
            assertEquals(4, board.landingRow(0));
            
            
        
    }
        
        @Test
        public void testDiagonalWin() {
            ConnectFourBoard board = new ConnectFourBoard();

            board.set(5, 0, ConnectFourBoard.P1);
            board.set(4, 1, ConnectFourBoard.P1);
            board.set(3, 2, ConnectFourBoard.P1);
            board.set(2, 3, ConnectFourBoard.P1);

            assertTrue(board.hasWon(ConnectFourBoard.P1));
        }
        
        @Test
        public void testInvalidColumnDropFails() {
            ConnectFourBoard board = new ConnectFourBoard();
            assertEquals(-1, board.drop(-1, ConnectFourBoard.P1));
            assertEquals(-1, board.drop(ConnectFourBoard.COLS, ConnectFourBoard.P1));
        }

        @Test
        public void testFullColumnDropFails() {
            ConnectFourBoard board = new ConnectFourBoard();

            for (int i = 0; i < ConnectFourBoard.ROWS; i++) {
                assertTrue(board.drop(0, ConnectFourBoard.P1) >= 0);
            }

            assertEquals(-1, board.drop(0, ConnectFourBoard.P2));
        }
        
        
        
}
