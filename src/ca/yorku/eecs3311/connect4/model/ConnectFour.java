package ca.yorku.eecs3311.connect4.model;

import ca.yorku.eecs3311.util.Observable;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
/**
 * Game model for Connect Four.
 *
 * This starter is intentionally small. Students are expected to evolve it to
 * support the full assignment requirements.
 */
public class ConnectFour extends Observable {
    private ConnectFourBoard board;
    private char whosTurn;
    private int numMoves;

    // TODO A2-16:
    // Add any additional model state you need.
    // Examples: move history, last move, game mode, scores, save metadata, etc.

    public ConnectFour() {
        this.board = new ConnectFourBoard();
        this.whosTurn = ConnectFourBoard.P1;
        this.numMoves = 0;
    }

    public ConnectFourBoard getBoard() {
        return this.board;
    }

    public char getWhosTurn() {
        return this.whosTurn;
    }

    public int getNumMoves() {
        return this.numMoves;
    }

    public char getToken(int row, int col) {
        return this.board.get(row, col);
    }
    
    
    ////
    /// 
    public boolean canMove(int col) {
        return !this.isGameOver() && this.board.columnHasSpace(col);
    }
/////

    public boolean move(int col) {
        if (this.isGameOver()) return false;

        int row = this.board.drop(col, this.whosTurn);
        if (row < 0) return false;

        this.numMoves++;

        if (!this.isGameOver()) {
            this.whosTurn = this.board.otherPlayer(this.whosTurn);
        }

        this.notifyObservers();
        return true;
    }

    /**
     * Remove the topmost token from a column.
     *
     * This is enough for the starter command demo, but students may redesign
     * undo/redo more cleanly using explicit history objects or snapshots.
     */
    public boolean undoLastTokenInColumn(int col) {
        if (!this.board.validColumn(col)) return false;

        for (int r = 0; r < ConnectFourBoard.ROWS; r++) {
            if (this.board.get(r, col) != ConnectFourBoard.EMPTY) {
                this.board.set(r, col, ConnectFourBoard.EMPTY);

                if (this.numMoves > 0) this.numMoves--;
                this.whosTurn = this.board.otherPlayer(this.whosTurn);
                this.notifyObservers();
                return true;
            }
        }

        return false;
    }

    public void reset() {
        this.board.clear();
        this.whosTurn = ConnectFourBoard.P1;
        this.numMoves = 0;
        this.notifyObservers();
    }

    public boolean isGameOver() {
        return this.board.getWinner() != ConnectFourBoard.EMPTY;
    }

    public char getWinner() {
        return this.board.getWinner();
    }

    public String getStatusMessage() {
        char winner = this.getWinner();

        if (winner == ConnectFourBoard.P1) return "Player X wins";
        if (winner == ConnectFourBoard.P2) return "Player O wins";
        if (winner == ConnectFourBoard.DRAW) return "Draw";

        return "Player " + this.whosTurn + " to move";
    }

    public ConnectFour copy() {
        ConnectFour copy = new ConnectFour();
        copy.board = this.board.copy();
        copy.whosTurn = this.whosTurn;
        copy.numMoves = this.numMoves;
        return copy;
    }

    // TODO A2-17:
    // Add save/load methods or move this responsibility to separate classes.
    public boolean saveToFile(String fileName) {
        try {
            FileWriter writer = new FileWriter(fileName);

            writer.write(this.whosTurn + "\n");
            writer.write(this.numMoves + "\n");

            for (int r = 0; r < ConnectFourBoard.ROWS; r++) {
                for (int c = 0; c < ConnectFourBoard.COLS; c++) {
                    writer.write(this.board.get(r, c));
                }
                writer.write("\n");
            }

            writer.close();
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    public boolean loadFromFile(String fileName) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader(fileName));

            String turnLine = reader.readLine();
            String movesLine = reader.readLine();

            if (turnLine == null || turnLine.length() == 0 || movesLine == null) {
                reader.close();
                return false;
            }

            char loadedTurn = turnLine.charAt(0);
            int loadedMoves = Integer.parseInt(movesLine);

            ConnectFourBoard loadedBoard = new ConnectFourBoard();

            for (int r = 0; r < ConnectFourBoard.ROWS; r++) {
                String line = reader.readLine();
                if (line == null || line.length() < ConnectFourBoard.COLS) {
                    reader.close();
                    return false;
                }

                for (int c = 0; c < ConnectFourBoard.COLS; c++) {
                    loadedBoard.set(r, c, line.charAt(c));
                }
            }

            reader.close();

            this.board = loadedBoard;
            this.whosTurn = loadedTurn;
            this.numMoves = loadedMoves;
            this.notifyObservers();
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}