package ca.yorku.eecs3311.connect4.model;

import java.util.Stack;

/**
 * Very small starter for undo/redo support.
 *
 * This is NOT intended to be the final design. It exists to give students a
 * place to start.
 */
public class CommandManager {
    private final Stack<GameCommand> undoStack = new Stack<GameCommand>();
    private final Stack<GameCommand> redoStack = new Stack<GameCommand>();

    public boolean execute(GameCommand command) {
        boolean ok = command.execute();
        if (ok) {
            this.undoStack.push(command);
            this.redoStack.clear();
        }
        return ok;
    }

    public boolean canUndo() {
        return !this.undoStack.isEmpty();
    }

    public boolean canRedo() {
        return !this.redoStack.isEmpty();
    }

    public boolean undo() {
        if (!this.canUndo()) return false;
        GameCommand command = this.undoStack.pop();
        boolean ok = command.undo();
        if (ok) this.redoStack.push(command);
        return ok;
    }

    public boolean redo() {
        if (!this.canRedo()) return false;
        GameCommand command = this.redoStack.pop();
        boolean ok = command.execute();
        if (ok) this.undoStack.push(command);
        return ok;
    }

    public void clear() {
        this.undoStack.clear();
        this.redoStack.clear();
    }

    // TODO A2-18:
    // Decide whether this class should expose history, command names,
    // maximum history size, or save/load integration.
}
