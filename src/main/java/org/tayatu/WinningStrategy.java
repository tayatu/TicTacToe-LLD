package org.tayatu;

public interface WinningStrategy {
   public GameResult checkWin(Board board, Player player, int totalMoves);

}
