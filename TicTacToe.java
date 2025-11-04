import java.util.Scanner;

public class TicTacToe {

    // Global variables for the game state
    private static char[] board = new char[10]; // 10 spaces, index 0 is ignored for easy 1-9 mapping
    private static char currentPlayer = 'X';
    private static boolean gameOn = true;
    private static Scanner scanner = new Scanner(System.in);

    /**
     * Main method to run the game loop.
     */
    public static void main(String[] args) {
        initializeBoard();
        System.out.println("Welcome to Console Tic-Tac-Toe!");
        System.out.println("Enter a number (1-9) to place your mark.");

        // Main game loop
        while (gameOn) {
            printBoard();
            getPlayerMove();
            checkGameState();
            switchPlayer();
        }
        scanner.close(); // Close the scanner when the game ends
    }

    // --- Core Game Functions ---

    /**
     * Sets up the board with numbers 1-9 so players know which position is which.
     */
    private static void initializeBoard() {
        for (int i = 1; i < 10; i++) {
            board[i] = (char) (i + '0'); // Convert number i to its character representation
        }
        // Index 0 can be kept empty or initialized to a specific character
        board[0] = ' '; 
    }

    /**
     * Prints the current state of the board to the console.
     */
    private static void printBoard() {
        System.out.println("\n-------------");
        System.out.println("| " + board[1] + " | " + board[2] + " | " + board[3] + " |");
        System.out.println("-------------");
        System.out.println("| " + board[4] + " | " + board[5] + " | " + board[6] + " |");
        System.out.println("-------------");
        System.out.println("| " + board[7] + " | " + board[8] + " | " + board[9] + " |");
        System.out.println("-------------");
    }

    /**
     * Prompts the current player for a move and updates the board.
     */
    private static void getPlayerMove() {
        int spot;
        boolean validInput = false;

        // Loop until a valid, empty spot is chosen
        while (!validInput) {
            System.out.print("Player " + currentPlayer + ", enter a spot (1-9): ");

            if (scanner.hasNextInt()) {
                spot = scanner.nextInt();

                if (spot >= 1 && spot <= 9) {
                    // Check if the spot is currently marked with a number (meaning it's empty)
                    if (board[spot] >= '1' && board[spot] <= '9') {
                        board[spot] = currentPlayer;
                        validInput = true;
                    } else {
                        System.out.println("Spot " + spot + " is already taken. Try again.");
                    }
                } else {
                    System.out.println("Invalid input. Please enter a number between 1 and 9.");
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // Consume the invalid input to prevent an infinite loop
            }
        }
    }

    /**
     * Checks if the current board state results in a win or a draw.
     */
    private static void checkGameState() {
        if (checkWin()) {
            printBoard();
            System.out.println("** Player " + currentPlayer + " WINS! **");
            gameOn = false;
        } else if (checkDraw()) {
            printBoard();
            System.out.println("** It's a DRAW! **");
            gameOn = false;
        }
    }

    /**
     * Checks all winning combinations (rows, columns, diagonals).
     * @return true if the current player has won, false otherwise.
     */
    private static boolean checkWin() {
        // Check Rows (1,2,3), (4,5,6), (7,8,9)
        if ((board[1] == currentPlayer && board[2] == currentPlayer && board[3] == currentPlayer) ||
            (board[4] == currentPlayer && board[5] == currentPlayer && board[6] == currentPlayer) ||
            (board[7] == currentPlayer && board[8] == currentPlayer && board[9] == currentPlayer)) {
            return true;
        }

        // Check Columns (1,4,7), (2,5,8), (3,6,9)
        if ((board[1] == currentPlayer && board[4] == currentPlayer && board[7] == currentPlayer) ||
            (board[2] == currentPlayer && board[5] == currentPlayer && board[8] == currentPlayer) ||
            (board[3] == currentPlayer && board[6] == currentPlayer && board[9] == currentPlayer)) {
            return true;
        }

        // Check Diagonals (1,5,9) and (3,5,7)
        if ((board[1] == currentPlayer && board[5] == currentPlayer && board[9] == currentPlayer) ||
            (board[3] == currentPlayer && board[5] == currentPlayer && board[7] == currentPlayer)) {
            return true;
        }

        return false;
    }

    /**
     * Checks if the board is full and no one has won.
     * @return true if it's a draw, false otherwise.
     */
    private static boolean checkDraw() {
        // A draw occurs if all spots are filled (not '1' through '9') and no winner is found.
        for (int i = 1; i < 10; i++) {
            // If any spot still has its initial number, the game is not over yet.
            if (board[i] >= '1' && board[i] <= '9') {
                return false;
            }
        }
        return true; // All spots are filled
    }

    /**
     * Switches the turn from 'X' to 'O' or vice-versa.
     */
    private static void switchPlayer() {
        if (currentPlayer == 'X') {
            currentPlayer = 'O';
        } else {
            currentPlayer = 'X';
        }
    }
}