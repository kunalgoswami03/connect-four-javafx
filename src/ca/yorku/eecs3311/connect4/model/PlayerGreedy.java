package ca.yorku.eecs3311.connect4.model;

import java.util.List;

/**
 * A simple greedy strategy.
 *
 * This is intentionally modest so students can improve or replace it.
 */
public class PlayerGreedy extends PlayerRandom {
    private final char me;

    public PlayerGreedy(char me) {
        this.me = me;
    }

    @Override
    public Move getMove(ConnectFour game) {
        List<Integer> legal = this.legalColumns(game);
        if (legal.isEmpty()) return null;

        for (int col : legal) {
            if (this.isWinningMove(game, col, this.me)) return new Move(col);
        }

        char other = game.getBoard().otherPlayer(this.me);
        for (int col : legal) {
            if (this.isWinningMove(game, col, other)) return new Move(col);
        }

        int bestCol = legal.get(0);
        int bestScore = Integer.MIN_VALUE;
        for (int col : legal) {
            int score = this.scoreAfterMove(game, col, this.me);
            if (score > bestScore || (score == bestScore && col < bestCol)) {
                bestScore = score;
                bestCol = col;
            }
        }
        return new Move(bestCol);
    }

    private boolean isWinningMove(ConnectFour game, int col, char player) {
        ConnectFour copy = game.copy();
        if (copy.getBoard().drop(col, player) < 0) return false;
        return copy.getBoard().hasWon(player);
    }

    protected int scoreAfterMove(ConnectFour game, int col, char player) {
        ConnectFour copy = game.copy();
        int row = copy.getBoard().drop(col, player);
        if (row < 0) return Integer.MIN_VALUE;

        int centerPreference = 10 - Math.abs(3 - col);
        int longest = this.longestLineThrough(copy.getBoard(), row, col, player);
        return 100 * longest + centerPreference;
    }

    private int longestLineThrough(ConnectFourBoard board, int row, int col, char player) {
        int best = 1;
        best = Math.max(best, this.lineLength(board, row, col, 0, 1, player));
        best = Math.max(best, this.lineLength(board, row, col, 1, 0, player));
        best = Math.max(best, this.lineLength(board, row, col, 1, 1, player));
        best = Math.max(best, this.lineLength(board, row, col, 1, -1, player));
        return best;
    }

    private int lineLength(ConnectFourBoard board, int row, int col, int drow, int dcol, char player) {
        return 1 + this.countDirection(board, row, col, drow, dcol, player)
                 + this.countDirection(board, row, col, -drow, -dcol, player);
    }

    private int countDirection(ConnectFourBoard board, int row, int col, int drow, int dcol, char player) {
        int count = 0;
        int rr = row + drow;
        int cc = col + dcol;
        while (board.validCoordinate(rr, cc) && board.get(rr, cc) == player) {
            count++;
            rr += drow;
            cc += dcol;
        }
        return count;
    }

    @Override
    public String getName() {
        return "Greedy";
    }

    // TODO A2-21:
    // Improve this strategy or add new strategies using the Strategy pattern.
}
