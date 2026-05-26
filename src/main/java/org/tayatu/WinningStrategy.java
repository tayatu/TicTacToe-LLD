package org.tayatu;

public interface WinningStrategy {
    GameResult checkWin(Board board, Player player);
}
