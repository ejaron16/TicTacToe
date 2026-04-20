import java.util.Random;
import java.util.Scanner;

public class TicTacToe {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        // UC1: Initialize the Board
        char[][] board = {
            {'-', '-', '-'},
            {'-', '-', '-'},
            {'-', '-', '-'}
        };

        // UC2: The Toss
        int toss = rand.nextInt(2);
        char humanSymbol = (toss == 0) ? 'X' : 'O';
        char computerSymbol = (toss == 0) ? 'O' : 'X';
        
        System.out.println("Toss Result: " + (toss == 0 ? "Human" : "Computer") + " starts!");
        System.out.println("Human: " + humanSymbol + " | Computer: " + computerSymbol);

        // --- UC3, UC4, & UC5: Validated Turn Logic ---
        
        boolean moveAccepted = false;

        // This loop keeps running until UC5 validation passes
        while (!moveAccepted) {
            // Show the board
            System.out.println("\n--- Current Board ---");
            System.out.println(board[0][0] + " | " + board[0][1] + " | " + board[0][2]);
            System.out.println(board[1][0] + " | " + board[1][1] + " | " + board[1][2]);
            System.out.println(board[2][0] + " | " + board[2][1] + " | " + board[2][2]);

            // UC3: Get Input
            System.out.print("\nHuman Player, enter slot (1-9): ");
            int slot = sc.nextInt();

            // UC4: Convert to Row/Col
            int row = (slot - 1) / 3;
            int col = (slot - 1) % 3;

            // UC5: Validation
            // 1. Check if the number is between 1-9 (0-2 for indices)
            if (row >= 0 && row <= 2 && col >= 0 && col <= 2) {
                
                // 2. Check if the spot is empty
                if (board[row][col] == '-') {
                    board[row][col] = humanSymbol; // Success!
                    moveAccepted = true; 
                    System.out.println("Move accepted!");
                } else {
                    System.out.println("Ouch! That spot is already taken. Try again.");
                }

            } else {
                System.out.println("Invalid input! Please pick a number between 1 and 9.");
            }
        }

        // Final board show
        System.out.println("\n--- Updated Board ---");
        System.out.println(board[0][0] + " | " + board[0][1] + " | " + board[0][2]);
        System.out.println(board[1][0] + " | " + board[1][1] + " | " + board[1][2]);
        System.out.println(board[2][0] + " | " + board[2][1] + " | " + board[2][2]);
    }
}