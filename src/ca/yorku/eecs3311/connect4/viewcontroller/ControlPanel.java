package ca.yorku.eecs3311.connect4.viewcontroller;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.HBox;

/**
 * Small collection of top-level controls for the GUI.
 */
public class ControlPanel extends HBox {
    private final ComboBox<String> opponentChoice = new ComboBox<String>();
    private final Button restartButton = new Button("Restart");
    private final Button undoButton = new Button("Undo");
    private final Button redoButton = new Button("Redo");
    
    private final Button saveButton = new Button("Save");
    private final Button loadButton = new Button("Load");

    // TODO A2-11:
    // Add Save and Load buttons and corresponding getters.
    // You may also want labels, score displays, player selectors, etc.

    public ControlPanel() {
        this.setSpacing(12);
        this.setPadding(new Insets(12));
        this.setStyle("-fx-alignment: center-left;");

        this.opponentChoice.getItems().addAll("Human", "Random", "Greedy");
        this.opponentChoice.getSelectionModel().select("Human");
        this.opponentChoice.setPrefWidth(120);
        this.opponentChoice.setStyle("-fx-font-size: 13px;");

        this.restartButton.setStyle(buttonStyle());
        this.undoButton.setStyle(buttonStyle());
        this.redoButton.setStyle(buttonStyle());
        this.saveButton.setStyle(buttonStyle());
        this.loadButton.setStyle(buttonStyle());

        this.getChildren().addAll(
            this.opponentChoice,
            this.restartButton,
            this.undoButton,
            this.redoButton,
            this.saveButton,
            this.loadButton
        );
    }

    private String buttonStyle() {
        return "-fx-font-size: 13px;" +
               "-fx-font-weight: bold;" +
               "-fx-background-radius: 10;" +
               "-fx-padding: 8 14 8 14;";
    }

    public ComboBox<String> getOpponentChoice() {
        return this.opponentChoice;
    }

    public Button getRestartButton() {
        return this.restartButton;
    }

    public Button getUndoButton() {
        return this.undoButton;
    }

    public Button getRedoButton() {
        return this.redoButton;
    }

    public Button getSaveButton() {
        return this.saveButton;
    }

    public Button getLoadButton() {
        return this.loadButton;
    }
}
