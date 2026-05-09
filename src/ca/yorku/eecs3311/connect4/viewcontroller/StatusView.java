package ca.yorku.eecs3311.connect4.viewcontroller;

import ca.yorku.eecs3311.connect4.model.ConnectFour;
import ca.yorku.eecs3311.util.Observable;
import ca.yorku.eecs3311.util.Observer;
import javafx.scene.control.Label;

/**
 * Tiny observer view showing the current status.
 */
public class StatusView extends Label implements Observer {
	public StatusView() {
        this.setStyle(
            "-fx-font-size: 16px;" +
            "-fx-font-weight: bold;" +
            "-fx-padding: 8 4 8 4;"
        );
    }

    @Override
    public void update(Observable observable) {
    	ConnectFour game = (ConnectFour) observable;
        this.setText("Status: " + game.getStatusMessage() + " | Moves: " + game.getNumMoves());

        // TODO A2-15:
        // Improve the status area.
        // You might show whose turn it is, winner, move number, hints, errors,
        // save/load messages, or strategy name.
    }
}
