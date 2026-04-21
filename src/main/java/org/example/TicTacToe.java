import java.util.Scanner;

public class TicTacToeUC3 {

    // Method to get user slot input
    public static int getUserInput() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a slot number (1-9): ");
        int slot = sc.nextInt();

        return slot; // return the entered value
    }

    public static void main(String[] args) {

        // Call method and store result
        int userSlot = getUserInput();

        // Display the entered slot
        System.out.println("You selected slot: " + userSlot);
    }
}

        }