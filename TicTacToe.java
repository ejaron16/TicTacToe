import java.util.Random;
import java.util.Scanner;

public class TicTacToe {
    public static void main(String[] args) {
        // UC1: Create and Initialize the Board
        char[][] board = {
            {'-', '-', '-'},
            {'-', '-', '-'},
            {'-', '-', '-'}
        };

        // Print the empty board
        System.out.println("Empty Board:");
        System.out.println(board[0][0] + " " + board[0][1] + " " + board[0][2]);
        System.out.println(board[1][0] + " " + board[1][1] + " " + board[1][2]);
        System.out.println(board[2][0] + " " + board[2][1] + " " + board[2][2]);

        // ---
        
        // UC2: The Toss
        Random rand = new Random();
        int toss = rand.nextInt(2); // Gives 0 or 1
        
        char humanSymbol;
        char computerSymbol;
        String firstPlayer;

        if (toss == 0) {
            firstPlayer = "Human";
            humanSymbol = 'X';
            computerSymbol = 'O';
        } else {
            firstPlayer = "Computer";
            humanSymbol = 'O';
            computerSymbol = 'X';
        }

        System.out.println("\n--- TOSS RESULT ---");
        System.out.println(firstPlayer + " starts the game!");
        System.out.println("Human: " + humanSymbol + " | Computer: " + computerSymbol);

        // ---

        // UC3: Get User Input
        Scanner sc = new Scanner(System.in);
        System.out.println("\nYour turn! Enter a slot number (1-9):");
        int slot = sc.nextInt();

        System.out.println("You chose slot: " + slot);
        
        // Simple display of progress
        System.out.println("Move recorded! (Logic for placing the mark comes in the next UC)");
    }
}