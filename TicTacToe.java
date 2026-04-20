import java.util.Random;

public class TicTacToe {
    static char humanSymbol;
    static char computerSymbol;
    static String currentPlayer;

    public static void main(String[] args) {
        Random rand = new Random();

        int toss = rand.nextInt(2);

        if (toss == 0) {
            System.out.println("Toss Result: Human plays first!");
            humanSymbol = 'X';
            computerSymbol = 'O';
            currentPlayer = "Human";
        } else {
            System.out.println("Toss Result: Computer plays first!");
            computerSymbol = 'X';
            humanSymbol = 'O';
            currentPlayer = "Computer";
        }

        System.out.println("Human: " + humanSymbol);
        System.out.println("Computer: " + computerSymbol);
    }
}