package org.tayatu;

public class DefaultStrategy implements WinningStrategy {

    @Override
    public GameResult checkWin(BoardView board, Player player) {
        int n = board.getBoardSize();
        PlayerType type = player.getPlayerType();

        for (int i = 0; i < n; i++) {
            if (isLineComplete(board, type, i, 0, 0, 1, n)) return GameResult.win(player);  // row i
            if (isLineComplete(board, type, 0, i, 1, 0, n)) return GameResult.win(player);  // col i
        }

        if (isLineComplete(board, type, 0, 0, 1, 1, n))      return GameResult.win(player); // main diagonal
        if (isLineComplete(board, type, 0, n - 1, 1, -1, n)) return GameResult.win(player); // anti-diagonal

        if (board.isFull()) return GameResult.draw();

        return GameResult.inProgress();
    }

    private boolean isLineComplete(BoardView board, PlayerType type,
                                   int startRow, int startCol,
                                   int rowStep, int colStep, int count) {
        for (int k = 0; k < count; k++) {
            if (board.getCell(startRow + k * rowStep, startCol + k * colStep) != type) {
                return false;
            }
        }
        return true;
    }
}
