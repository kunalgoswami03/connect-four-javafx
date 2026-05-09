package ca.yorku.eecs3311.connect4.viewcontroller;

import ca.yorku.eecs3311.connect4.model.ConnectFour;
import ca.yorku.eecs3311.connect4.model.ConnectFourBoard;
import ca.yorku.eecs3311.util.Observable;
import ca.yorku.eecs3311.util.Observer;
import javafx.geometry.Insets;
import javafx.scene.layout.GridPane;

/**
 * Visual representation of the board.
 *
 * This version is intentionally basic. It compiles and runs, but students are
 * expected to improve it substantially.
 */
public class BoardView extends GridPane implements Observer {
    private final CellView[][] cells = new CellView[ConnectFourBoard.ROWS][ConnectFourBoard.COLS];

    public BoardView() {
    	 this.setHgap(8);
         this.setVgap(8);
         this.setPadding(new Insets(15));
         this.setStyle(
             "-fx-background-color: #1f4e79;" +
             "-fx-background-radius: 20;" +
             "-fx-border-radius: 20;" +
             "-fx-border-color: #163a5a;" +
             "-fx-border-width: 3px;"
         );

         for (int r = 0; r < ConnectFourBoard.ROWS; r++) {
             for (int c = 0; c < ConnectFourBoard.COLS; c++) {
                 CellView cell = new CellView(r, c);
                 cell.setText("");
                 cell.setStyle(
                     "-fx-font-size: 22px;" +
                     "-fx-font-weight: bold;" +
                     "-fx-background-radius: 35;" +
                     "-fx-border-radius: 35;" +
                     "-fx-border-color: #444444;" +
                     "-fx-border-width: 2px;" +
                     "-fx-background-color: #d9d9d9;"
                 );
                 this.cells[r][c] = cell;
                 this.add(cell, c, r);
             }
         }
        // TODO A2-7:
        // Replace text-based cells with a richer visual design.
        // For example: colored circles, images, custom panes, or CSS classes.
    }

    public CellView getCell(int row, int col) {
        return this.cells[row][col];
    }

    @Override
    public void update(Observable observable) {
    	 ConnectFour game = (ConnectFour) observable;
         for (int r = 0; r < ConnectFourBoard.ROWS; r++) {
             for (int c = 0; c < ConnectFourBoard.COLS; c++) {
                 char token = game.getToken(r, c);

                 if (token == ConnectFourBoard.P1) {
                     this.cells[r][c].setText("X");
                     this.cells[r][c].setStyle(
                         "-fx-font-size: 22px;" +
                         "-fx-font-weight: bold;" +
                         "-fx-text-fill: white;" +
                         "-fx-background-radius: 35;" +
                         "-fx-border-radius: 35;" +
                         "-fx-border-color: #8b1e1e;" +
                         "-fx-border-width: 2px;" +
                         "-fx-background-color: #d9534f;"
                     );
                 } else if (token == ConnectFourBoard.P2) {
                     this.cells[r][c].setText("O");
                     this.cells[r][c].setStyle(
                         "-fx-font-size: 22px;" +
                         "-fx-font-weight: bold;" +
                         "-fx-text-fill: white;" +
                         "-fx-background-radius: 35;" +
                         "-fx-border-radius: 35;" +
                         "-fx-border-color: #0c3c60;" +
                         "-fx-border-width: 2px;" +
                         "-fx-background-color: #0275d8;"
                     );
                 } else {
                     this.cells[r][c].setText("");
                     this.cells[r][c].setStyle(
                         "-fx-font-size: 22px;" +
                         "-fx-font-weight: bold;" +
                         "-fx-background-radius: 35;" +
                         "-fx-border-radius: 35;" +
                         "-fx-border-color: #444444;" +
                         "-fx-border-width: 2px;" +
                         "-fx-background-color: #d9d9d9;"
                     );
                 }

                // TODO A2-8:
                // Update the visual appearance of each cell here.
                // Example: set CSS style classes based on X / O / empty.
            }
        }

        // TODO A2-9:
        // You may also wish to highlight the winning line or show the last move.
    }
}
