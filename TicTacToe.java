import java.util.Random;
import java.util.Scanner;

public class TicTacToe {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        // --- UC1: Initialize Board ---
        char[][] board = {
            {'-', '-', '-'},
            {'-', '-', '-'},
            {'-', '-', '-'}
        };

        // --- UC2: The Toss ---
        int toss = rand.nextInt(2);
        char humanSymbol, computerSymbol;
        String currentPlayer;

        if (toss == 0) {
            currentPlayer = "Human";
            humanSymbol = 'X';
            computerSymbol = 'O';
        } else {
            currentPlayer = "Computer";
            humanSymbol = 'O';
            computerSymbol = 'X';
        }

        System.out.println("Toss Result: " + currentPlayer + " starts!");
        System.out.println("Human: " + humanSymbol + " | Computer: " + computerSymbol);

        // --- UC3 & UC4: The Turn Logic ---
        // For now, let's just do the Human's first move to keep it simple
        
        System.out.println("\n--- Current Board ---");
        System.out.println(board[0][0] + " | " + board[0][1] + " | " + board[0][2]);
        System.out.println(board[1][0] + " | " + board[1][1] + " | " + board[1][2]);
        System.out.println(board[2][0] + " | " + board[2][1] + " | " + board[2][2]);

        System.out.println("\nHuman Player, enter slot (1-9):");
        int slot = sc.nextInt();

        // UC4: Convert Slot to Row/Col
        int row = (slot - 1) / 3;
        int col = (slot - 1) % 3;

        // Place the mark
        board[row][col] = humanSymbol;

        // Show the updated board
        System.out.println("\n--- Updated Board ---");
        System.out.println(board[0][0] + " | " + board[0][1] + " | " + board[0][2]);
        System.out.println(board[1][0] + " | " + board[1][1] + " | " + board[1][2]);
        System.out.println(board[2][0] + " | " + board[2][1] + " | " + board[2][2]);
        
        System.out.println("\nMove complete! Next steps would be checking for a win and computer moves.");
    }
}