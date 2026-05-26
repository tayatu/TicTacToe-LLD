package org.tayatu;

import com.sun.jdi.CharType;

import java.util.UUID;

public class Player {
    private final String name;
    private final String id;
    private final PlayerType playerType;

    public  Player(String name, PlayerType playerType) {
        this.name = name;
        this.id = UUID.randomUUID().toString();
        this.playerType = playerType;
    }

    public PlayerType getPlayerType() {
        return  playerType;
    }
}
