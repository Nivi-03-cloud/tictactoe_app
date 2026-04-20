import java.util.Random;

public class TossGame {

    public static void main(String[] args) {

        Random random = new Random();

        int toss = random.nextInt(2);

        String currentPlayer;
        char player1Symbol;
        char player2Symbol;

        if (toss == 0) {
            currentPlayer = "Player 1";
            player1Symbol = 'X';
            player2Symbol = 'O';

            System.out.println("Player 1 starts the game.");
            System.out.println("Player 1 symbol: " + player1Symbol);
            System.out.println("Player 2 symbol: " + player2Symbol);
        } else {
            currentPlayer = "Player 2";
            player1Symbol = 'O';
            player2Symbol = 'X';

            System.out.println("Player 2 starts the game.");
            System.out.println("Player 1 symbol: " + player1Symbol);
            System.out.println("Player 2 symbol: " + player2Symbol);
        }

        System.out.println("Current Player: " + currentPlayer);
    }
}
