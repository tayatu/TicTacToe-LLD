package org.tayatu;

public interface WinningStrategy {
    GameResult checkWin(BoardView board, Player player);
}
