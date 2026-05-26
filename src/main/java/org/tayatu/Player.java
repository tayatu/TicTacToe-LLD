package org.tayatu;

import java.util.UUID;

public class Player {
    private final String name;
    private final String id;
    private final PlayerType playerType;
    private final MoveProvider moveProvider;

    public Player(String name, PlayerType playerType) {
        this(name, playerType, null);
    }

    public Player(String name, PlayerType playerType, MoveProvider moveProvider) {
        this.name = name;
        this.id = UUID.randomUUID().toString();
        this.playerType = playerType;
        this.moveProvider = moveProvider;
    }

    public boolean isBot() {
        return moveProvider != null;
    }

    public Coordinate makeMove(BoardView board) {
        if (!isBot()) {
            throw new IllegalStateException(name + " is a human player — provide coordinates manually");
        }
        return moveProvider.getNextMove(board, playerType);
    }

    public String getName() { return name; }
    public String getId() { return id; }
    public PlayerType getPlayerType() { return playerType; }
}
