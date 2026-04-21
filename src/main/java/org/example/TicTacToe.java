import java.util.Random;
 public class TicTacToe {
            public static void main(String[] args) {

                // Step 1: Create Random object
                Random rand = new Random();

                // Step 2: Toss (0 or 1)
                int toss = rand.nextInt(2);

                // Step 3: Game state variables
                char player1Symbol, player2Symbol;
                String currentPlayer;

                // Step 4: Assign symbols and decide first player
                if (toss == 0) {
                    player1Symbol = 'X';
                    player2Symbol = 'O';
                    currentPlayer = "Player 1";
                } else {
                    player1Symbol = 'O';
                    player2Symbol = 'X';
                    currentPlayer = "Player 2";
                }

                // Step 5: Display results
                System.out.println("Toss Result: " + (toss == 0 ? "Player 1 starts" : "Player 2 starts"));
                System.out.println("Player 1 Symbol: " + player1Symbol);
                System.out.println("Player 2 Symbol: " + player2Symbol);
                System.out.println("Current Turn: " + currentPlayer);
            }
        }