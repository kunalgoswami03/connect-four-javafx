package ca.yorku.eecs3311.connect4.viewcontroller;

import ca.yorku.eecs3311.connect4.model.CommandManager;
import ca.yorku.eecs3311.connect4.model.ConnectFour;
import ca.yorku.eecs3311.connect4.model.DropTokenCommand;
import ca.yorku.eecs3311.connect4.model.Move;
import ca.yorku.eecs3311.connect4.model.Player;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;

/**
 * Controller for board-button presses.
 * Executes player moves, AI move, and enforces game rules. 
 * This class is deliberately simple so students can refactor toward a cleaner
 * MVC design.
 * 
 */
public class DropTokenEventHandler implements EventHandler<ActionEvent> {
    private final ConnectFour game;
    private final CommandManager commandManager;
    private Player opponent;

    public DropTokenEventHandler(ConnectFour game, CommandManager commandManager, Player opponent) {
        this.game = game;
        this.commandManager = commandManager;
        this.opponent = opponent;
    }

    public void setOpponent(Player opponent) {
        this.opponent = opponent;
    }
    public boolean isPlayerAI() {
    	return this.opponent != null;
    }

    @Override
    public void handle(ActionEvent event) {
        if (!(event.getSource() instanceof CellView)) return;
        if (this.game.isGameOver()) return;

        CellView cell = (CellView) event.getSource();
        int selectedColumn = cell.getColIndex();

        // TODO A2-12:
        // Decide whether clicking ANY cell in a column should drop in that
        // column, or whether you want a different UI such as top-row buttons.
        // If you change the view design, update the controller accordingly.
        if (!this.game.canMove(selectedColumn)) return;
        boolean moved = this.commandManager.execute(new DropTokenCommand(this.game, selectedColumn));
        if (moved) {
            this.maybeMakeComputerMove();
        }

        // TODO A2-13:
        // Add richer controller behaviour here:
        // - disable input during computer turn
        // - animate drops
        // - update move history
        // - detect/save last move
    }

    private void maybeMakeComputerMove() {
        if (this.opponent == null || this.game.isGameOver()) return;

        Move move = this.opponent.getMove(this.game);
        if (move != null && !this.game.isGameOver() && this.game.canMove(move.getColumn())) {
            this.commandManager.execute(new DropTokenCommand(this.game, move.getColumn()));
        }

        // TODO A2-14:
        // For a cleaner design, you may move opponent-turn logic elsewhere.
        // Example: a dedicated game controller or turn manager.
    }
}