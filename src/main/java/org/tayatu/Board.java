package org.tayatu;

import java.util.Arrays;

public class Board implements BoardView {
    private final int boardSize;
    private final PlayerType[][] gameBoard;

    public Board(int boardSize) {
        if (boardSize < 3) throw new IllegalArgumentException("Board size must be at least 3");
        this.boardSize = boardSize;
        this.gameBoard = new PlayerType[boardSize][boardSize];
    }

    public void setCoordinate(Coordinate coordinate, PlayerType playerType) {
        if (coordinate == null || coordinate.x() < 0 || coordinate.y() < 0
                || coordinate.x() >= boardSize || coordinate.y() >= boardSize) {
            throw new IllegalArgumentException(
                    "Coordinates must be in range [0, " + (boardSize - 1) + "]");
        }
        if (gameBoard[coordinate.x()][coordinate.y()] != null) {
            throw new IllegalArgumentException(
                    "Cell (" + coordinate.x() + "," + coordinate.y() + ") is already occupied");
        }
        gameBoard[coordinate.x()][coordinate.y()] = playerType;
    }

    public PlayerType getCell(int row, int col) {
        return gameBoard[row][col];
    }

    // Returns a defensive copy — callers cannot mutate internal state
    public PlayerType[][] getGameBoard() {
        PlayerType[][] copy = new PlayerType[boardSize][];
        for (int i = 0; i < boardSize; i++) {
            copy[i] = Arrays.copyOf(gameBoard[i], boardSize);
        }
        return copy;
    }

    public boolean isFull() {
        for (int i = 0; i < boardSize; i++) {
            for (int j = 0; j < boardSize; j++) {
                if (gameBoard[i][j] == null) return false;
            }
        }
        return true;
    }

    public int getBoardSize() {
        return boardSize;
    }

    public void printBoard() {
        for (int i = 0; i < boardSize; i++) {
            for (int j = 0; j < boardSize; j++) {
                System.out.print(gameBoard[i][j] == null ? "." : gameBoard[i][j]);
                if (j < boardSize - 1) System.out.print("|");
            }
            System.out.println();
            if (i < boardSize - 1) System.out.println("-".repeat(boardSize * 2 - 1));
        }
        System.out.println();
    }
}
