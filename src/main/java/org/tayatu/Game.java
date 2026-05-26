package org.tayatu;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Game {
    private final Board board;
    private final List<Player> players;
    private final  List<Move>moves;
    private final WinningStrategy winningStrategy;

    public  Game(Board board, List<Player>players, WinningStrategy winningStrategy) {
        validatePlayers(players);
        this.moves = new ArrayList<>();
        this.players = players;
        this.winningStrategy = winningStrategy;

        this.board = board;
    }

    public Game(int BoardSize, List<Player> players, WinningStrategy winningStrategy) {
        this(new Board(BoardSize), players, winningStrategy );
    }

    private void validatePlayers(List<Player> players) {
        if(players == null){
            throw new  IllegalArgumentException("players cannot be null");
        }
        if(players.size() != 2 ){
            throw  new IllegalArgumentException("There should be exactly 2 players");
        }
        if(players.getFirst().getPlayerType() == players.getLast().getPlayerType()){
            throw  new IllegalArgumentException("Both Values cant choose the same value. -> " + players.getFirst().getPlayerType());
        }
    }


    public GameResult play(Player player, Coordinate coordinate) throws IllegalArgumentException {
        if(moves.getLast()!= null && moves.getLast().playerType() == player.getPlayerType()){
            throw new IllegalArgumentException("Invalid Move. Same Player");
        }
        moves.add(new Move(player.getPlayerType(), coordinate));
        board.setCoordinate(coordinate, player.getPlayerType());
        return winningStrategy.checkWin(board , player, moves.size());
    }
}
