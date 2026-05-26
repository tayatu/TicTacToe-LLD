package org.tayatu;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RandomMoveProvider implements MoveProvider {
    private final Random random = new Random();

    @Override
    public Coordinate getNextMove(BoardView board, PlayerType playerType) {
        int size = board.getBoardSize();
        List<Coordinate> available = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board.getCell(i, j) == null) {
                    available.add(new Coordinate(i, j));
                }
            }
        }
        if (available.isEmpty()) {
            throw new IllegalStateException("No available moves on the board");
        }
        return available.get(random.nextInt(available.size()));
    }
}
