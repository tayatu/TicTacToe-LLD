package org.tayatu;

import java.util.Optional;

public class GameResult {

    public enum Status {
        WIN,
        DRAW,
        IN_PROGRESS
    }

    private final Status status;
    private final Player winner;

    private GameResult(Status status, Player winner) {
        this.status = status;
        this.winner = winner;
    }

    public static GameResult win(Player winner) {
        return new GameResult(Status.WIN, winner);
    }

    public static GameResult draw() {
        return new GameResult(Status.DRAW, null);
    }

    public static GameResult inProgress() {
        return new GameResult(Status.IN_PROGRESS, null);
    }

    public Status getStatus() {
        return status;
    }

    public Optional<Player> getWinner() {
        return Optional.ofNullable(winner);
    }
}
