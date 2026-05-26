package org.tayatu;
public class Board {
    private final int boardSize;
    private final PlayerType[][] gameBoard;

    public Board(int boardSize) {
        this.boardSize = boardSize;
        this.gameBoard = new PlayerType[boardSize][boardSize];
    }

    public void setCoordinate(Coordinate coordinate, PlayerType playerType) {

        if(coordinate == null || coordinate.x() <0 || coordinate.y()<0 || coordinate.x()>=this.boardSize || coordinate.y()>=this.boardSize) {
            throw  new IllegalArgumentException("Please Enter valid coordinates. X & Y should be in range of 0 to " + (boardSize-1));
        }

        if(this.gameBoard[coordinate.x()][coordinate.y()] != null) {
            throw new  IllegalArgumentException("Value is already filled here");
        }

        this.gameBoard[coordinate.x()][coordinate.y()] = playerType;
    }

    public PlayerType[][] getGameBoard() {
        return this.gameBoard;
    }

    public int getBoardSize() {
        return boardSize;
    }
}
