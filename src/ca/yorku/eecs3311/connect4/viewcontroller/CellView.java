package ca.yorku.eecs3311.connect4.viewcontroller;

import javafx.scene.control.Button;

/**
 * One clickable cell in the Connect Four board view.
 *
 * Students may redesign this completely. For example, a cell could become a
 * StackPane containing a Circle, image, label, etc.
 */
public class CellView extends Button {
    private final int row;
    private final int col;

    public CellView(int row, int col) {
    	  this.row = row;
          this.col = col;
          this.setMinSize(70, 70);
          this.setPrefSize(70, 70);
          this.setMaxSize(70, 70);
          this.setFocusTraversable(false);
          this.setStyle(
              "-fx-font-size: 22px;" +
              "-fx-font-weight: bold;" +
              "-fx-background-radius: 35;" +
              "-fx-border-radius: 35;" +
              "-fx-border-color: #444444;" +
              "-fx-border-width: 2px;"
          );
        // TODO A2-10:
        // Add style classes, graphics, tooltips, hover behaviour, etc.
    }

    public int getRowIndex() {
        return this.row;
    }

    public int getColIndex() {
        return this.col;
    }
}
