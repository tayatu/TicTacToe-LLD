package org.tayatu;

public interface MoveProvider {
    Coordinate getNextMove(Board board, PlayerType playerType);
}
