package org.tayatu;

import java.util.ArrayList;
import java.util.List;

public class Game {
    private final Board board;
    private final List<Player> players;
    private final List<Move> moves;
    private final WinningStrategy winningStrategy;
    private int currentPlayerIndex;
    private boolean isGameOver;

    public Game(Board board, List<Player> players, WinningStrategy winningStrategy) {
        validatePlayers(players);
        this.board = board;
        this.players = players;
        this.winningStrategy = winningStrategy;
        this.moves = new ArrayList<>();
        this.currentPlayerIndex = 0;
        this.isGameOver = false;
    }

    public Game(int boardSize, List<Player> players, WinningStrategy winningStrategy) {
        this(new Board(boardSize), players, winningStrategy);
    }

    public GameResult play(Coordinate coordinate) {
        if (isGameOver) {
            throw new IllegalStateException("Game is already over");
        }
        Player currentPlayer = players.get(currentPlayerIndex);
        board.setCoordinate(coordinate, currentPlayer.getPlayerType());
        moves.add(new Move(currentPlayer.getPlayerType(), coordinate));

        GameResult result = winningStrategy.checkWin(board, currentPlayer);

        if (result.getStatus() != GameResult.Status.IN_PROGRESS) {
            isGameOver = true;
        } else {
            currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
        }
        return result;
    }

    public Player getCurrentPlayer() {
        return players.get(currentPlayerIndex);
    }

    public BoardView getBoard() {
        return board;
    }

    public void printBoard() {
        board.printBoard();
    }

    public List<Move> getMoves() {
        return List.copyOf(moves);
    }

    public boolean isGameOver() {
        return isGameOver;
    }

    private void validatePlayers(List<Player> players) {
        if (players == null || players.size() < 2) {
            throw new IllegalArgumentException("At least 2 players are required");
        }
        long distinctTypes = players.stream()
                .map(Player::getPlayerType)
                .distinct()
                .count();
        if (distinctTypes != players.size()) {
            throw new IllegalArgumentException("Each player must have a unique PlayerType");
        }
    }
}
