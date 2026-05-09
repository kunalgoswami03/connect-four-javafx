package ca.yorku.eecs3311.connect4.model;

/**
 * Starter command for dropping a token in one column.
 *
 * Students may redesign this to store richer undo/redo information.
 */
public class DropTokenCommand implements GameCommand {
    private final ConnectFour game;
    private final int column;

    public DropTokenCommand(ConnectFour game, int column) {
        this.game = game;
        this.column = column;
    }

    @Override
    public boolean execute() {
        return this.game.move(this.column);
    }

    @Override
    public boolean undo() {
        return this.game.undoLastTokenInColumn(this.column);
    }

    @Override
    public String getName() {
        return "DropToken(" + this.column + ")";
    }

    // TODO A2-19:
    // Consider whether undo should restore a full snapshot or explicit row/token
    // information rather than just removing from the same column.
}
