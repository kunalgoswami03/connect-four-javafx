package ca.yorku.eecs3311.connect4.viewcontroller;

import ca.yorku.eecs3311.connect4.model.CommandManager;
import ca.yorku.eecs3311.connect4.model.ConnectFour;
import ca.yorku.eecs3311.connect4.model.ConnectFourBoard;
import ca.yorku.eecs3311.connect4.model.OpponentFactory;
import ca.yorku.eecs3311.connect4.model.Player;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import javafx.stage.FileChooser;
import java.io.File;


/**
 * JavaFX entry point for the assignment starter.
 *
 * IMPORTANT:
 * This file is intentionally a STARTER and not a finished solution.
 * Students should extend/refactor it using MVC and design patterns. 
 * initialized the model, view , controller, and sets up the event handling. 
 */
public class ConnectFourApplication extends Application {
    // REMEMBER: To run this in the lab put
    // --module-path "/usr/share/openjfx/lib" --add-modules javafx.controls,javafx.fxml
    // in the run configuration under VM arguments.

    @Override
    public void start(Stage stage) throws Exception {
        // ================================================================
        // MODEL
        // ================================================================
        ConnectFour game = new ConnectFour();
        CommandManager commandManager = new CommandManager();

        // TODO A2-1:
        // Decide whether this class should create ALL model objects directly,
        // or whether some of this setup belongs in helper/factory classes.

        // ================================================================
        // VIEWS
        // ================================================================
        BoardView boardView = new BoardView();
        StatusView statusView = new StatusView();
        ControlPanel controlPanel = new ControlPanel();

        // TODO A2-2:
        // Improve the GUI so the board uses tokens/images/circles instead of
        // plain button text. You may also add menus, labels, score views, etc.

        // ================================================================
        // CONTROLLERS
        // ================================================================
        Player opponent = null; // Human vs Human by default.
        DropTokenEventHandler boardHandler = new DropTokenEventHandler(game, commandManager, opponent);

        // TODO A2-3:
        // Consider whether one controller class is enough. You may want
        // separate controllers/handlers for board clicks, restart, save/load,
        // undo/redo, and opponent selection.

        // ================================================================
        // VIEW -> CONTROLLER hookup
        // ================================================================
        for (int r = 0; r < ConnectFourBoard.ROWS; r++) {
            for (int c = 0; c < ConnectFourBoard.COLS; c++) {
                boardView.getCell(r, c).setOnAction(boardHandler);
            }
        }

        controlPanel.getRestartButton().setOnAction(e -> {
            commandManager.clear();
            game.reset();
        });

        controlPanel.getUndoButton().setOnAction(e -> {
        	commandManager.undo();
        	if(boardHandler.isPlayerAI()) {
        		commandManager.undo();
        	}
        });
        controlPanel.getRedoButton().setOnAction(e -> {
        	commandManager.redo();
        	if(boardHandler.isPlayerAI()) {
        		commandManager.redo();
        	}
        });

        controlPanel.getOpponentChoice().setOnAction(e -> {
            String selected = controlPanel.getOpponentChoice().getValue();
            if ("Human".equalsIgnoreCase(selected)) {
                boardHandler.setOpponent(null);
            } else {
                boardHandler.setOpponent(OpponentFactory.create(selected, ConnectFourBoard.P2));
            }
        });
        
        
        controlPanel.getSaveButton().setOnAction(e -> {
            FileChooser chooser = new FileChooser();
            chooser.setTitle("Save Connect Four Game");
            chooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Text Files", "*.txt")
            );
            File file = chooser.showSaveDialog(stage);
            if (file != null) {
                game.saveToFile(file.getAbsolutePath());
            }
        });

        controlPanel.getLoadButton().setOnAction(e -> {
            FileChooser chooser = new FileChooser();
            chooser.setTitle("Load Connect Four Game");
            chooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Text Files", "*.txt")
            );
            File file = chooser.showOpenDialog(stage);
            if (file != null) {
                boolean loaded = game.loadFromFile(file.getAbsolutePath());
                if (loaded) {
                    commandManager.clear();
                }
            }
        });


        // TODO A2-4:
        // Add save/load buttons and connect them to controller logic.
        // Add any other GUI events required by your design.

        // ================================================================
        // MODEL -> VIEW hookup
        // ================================================================
        game.attach(boardView);
        game.attach(statusView);
        game.notifyObservers();

        // TODO A2-5:
        // You may attach additional observers here such as a move-history view,
        // score view, current-player view, etc.

        // ================================================================
        // LAYOUT
        // ================================================================
        VBox top = new VBox();
        top.setPadding(new Insets(10));
        top.getChildren().addAll(controlPanel, statusView);

        BorderPane root = new BorderPane();
        root.setTop(top);
        root.setCenter(boardView);

        Scene scene = new Scene(root, 760, 700);
        stage.setTitle("Connect Four");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();

        // TODO A2-6:
        // Add CSS styling, images, a nicer window size, and any other UX
        // improvements your version of the assignment requires.
    }

    public static void main(String[] args) {
        launch(args);
    }
}