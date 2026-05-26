package org.tayatu;

public class DefaultStrategy implements  WinningStrategy {
    @Override
    public GameResult checkWin(Board board, Player player, int totalMoves) {
        board.getGameBoard();
        int boardSize =  board.getBoardSize();
        for(int i=0;i<boardSize;i++){
            int cnt1=0;
            for(int j=0;j<boardSize;j++){
                if(board.getGameBoard()[i][j]==player.getPlayerType()){
                    cnt1++;
                }
            }

            if(cnt1 == boardSize){
                return  GameResult.WIN;
            }
        }

        for(int j=0;j<boardSize;j++){
            int cnt1=0;
            for(int i=0;i<boardSize;i++){
                if(board.getGameBoard()[i][j]==player.getPlayerType()){
                    cnt1++;
                }
            }
            if(cnt1 == boardSize){
                return  GameResult.WIN;
            }
        }
        for(int i=0;i<boardSize;i++){
            int cnt1=0;
            int cnt2=0;
            if(board.getGameBoard()[i][i]==player.getPlayerType()){
                cnt1++;
            }
            if(board.getGameBoard()[boardSize - 1- i][boardSize - 1-i]==player.getPlayerType()){
                cnt2++;
            }
            if(cnt1 == boardSize || cnt2 == boardSize){
                return  GameResult.WIN;
            }
        }


        if(totalMoves == board.getBoardSize() * board.getBoardSize()){
            return  GameResult.DRAW;
        }

        return  GameResult.CONTINUE;
    }
}
