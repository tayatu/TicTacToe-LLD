package org.tayatu;

public interface MoveProvider {
    Coordinate getNextMove(BoardView board, PlayerType playerType);
}
