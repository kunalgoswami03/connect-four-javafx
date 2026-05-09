package ca.yorku.eecs3311.connect4.model;

/**
 * Simple factory / strategy bootstrap.
 */
public class OpponentFactory {
    public static Player create(String type, char token) {
        if (type == null) return new PlayerHuman();
        if (type.equalsIgnoreCase("human")) return new PlayerHuman();
        if (type.equalsIgnoreCase("random")) return new PlayerRandom();
        if (type.equalsIgnoreCase("greedy")) return new PlayerGreedy(token);

        // TODO A2-20:
        // Support more strategies here, e.g. defensive, minimax, replay, etc.
        return new PlayerHuman();
    }
}
