package org.tayatu;

public interface BoardView {
    int getBoardSize();
    PlayerType getCell(int row, int col);
    boolean isFull();
}
