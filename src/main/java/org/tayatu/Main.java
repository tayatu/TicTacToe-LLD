package org.tayatu;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Tic-Tac-Toe ===");
        System.out.println("1 = Bot vs Bot  |  2 = Human vs Bot\n");

        Scanner scanner = new Scanner(System.in);
        int choice = scanner.nextInt();

        Player player1, player2;
        if (choice == 2) {
            player1 = new Player("You", PlayerType.X);
            player2 = new Player("Bot", PlayerType.O, new RandomMoveProvider());
        } else {
            player1 = new Player("AlphaBot", PlayerType.X, new RandomMoveProvider());
            player2 = new Player("BetaBot",  PlayerType.O, new RandomMoveProvider());
        }

        Game game = new Game(3, List.of(player1, player2), new DefaultStrategy());

        GameResult result = GameResult.inProgress();
        do {
            Player current = game.getCurrentPlayer();
            Coordinate move;

            if (current.isBot()) {
                move = current.makeMove(game.getBoard());
                System.out.println(current.getName() + " (" + current.getPlayerType() + ") plays: "
                        + move.x() + "," + move.y());
            } else {
                System.out.print(current.getName() + " (" + current.getPlayerType() + ") — enter row col: ");
                move = new Coordinate(scanner.nextInt(), scanner.nextInt());
            }

            try {
                result = game.play(move);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid move: " + e.getMessage());
                continue;
            }

            game.getBoard().printBoard();

        } while (result.getStatus() == GameResult.Status.IN_PROGRESS);

        if (result.getStatus() == GameResult.Status.WIN) {
            result.getWinner().ifPresent(w -> System.out.println(w.getName() + " wins!"));
        } else {
            System.out.println("It's a draw!");
        }

        scanner.close();
    }
}
