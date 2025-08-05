// Connect4.java

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class connect4 {

    // Board constants
    private static final int ROWS = 6;
    private static final int COLS = 7;
    private static final char PLAYER_PIECE = 'P';
    private static final char COMPUTER_PIECE = 'C';
    private static final char EMPTY_SLOT = ' ';

    public static void main(String[] args) {
        char[][] board = createBoard();
        boolean gameOver = false;
        boolean playerTurn = true; // true for Player, false for Computer
        Scanner scanner = new Scanner(System.in);

        while (!gameOver) {
            displayBoard(board);
            char currentPlayerPiece = playerTurn ? PLAYER_PIECE : COMPUTER_PIECE;

            if (playerTurn) {
                playerTurn(board, scanner);
            } else {
                computerTurn(board);
            }

            if (checkWinner(board, currentPlayerPiece)) {
                displayBoard(board);
                if (playerTurn) {
                    System.out.println("Congratulations! Player " + PLAYER_PIECE + " wins!");
                } else {
                    System.out.println("Computer " + COMPUTER_PIECE + " wins! Better luck next time.");
                }
                gameOver = true;
            } else if (isBoardFull(board)) {
                displayBoard(board);
                System.out.println("The game is a tie!");
                gameOver = true;
            }
            playerTurn = !playerTurn;
        }
        scanner.close();
    }

    public static char[][] createBoard() {
        char[][] board = new char[ROWS][COLS];
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                board[r][c] = EMPTY_SLOT;
            }
        }
        return board;
    }

    public static void displayBoard(char[][] board) {
        System.out.println(" 1 2 3 4 5 6 7");
        System.out.println("---------------");
        for (int r = ROWS - 1; r >= 0; r--) {
            System.out.print("|");
            for (int c = 0; c < COLS; c++) {
                System.out.print(board[r][c] + "|");
            }
            System.out.println();
        }
        System.out.println("---------------");
    }

    public static void playerTurn(char[][] board, Scanner scanner) {
        while (true) {
            System.out.print("Player " + PLAYER_PIECE + ", choose a column (1-" + COLS + "): ");
            int col;
            try {
                col = Integer.parseInt(scanner.next()) - 1;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            if (col >= 0 && col < COLS && isValidLocation(board, col)) {
                int row = getNextOpenRow(board, col);
                dropPiece(board, row, col, PLAYER_PIECE);
                break;
            } else {
                System.out.println("Invalid or full column. Please choose another one.");
            }
        }
    }

    public static void computerTurn(char[][] board) {
        Random rand = new Random();
        List<Integer> validCols = new ArrayList<>();
        for (int c = 0; c < COLS; c++) {
            if (isValidLocation(board, c)) {
                validCols.add(c);
            }
        }
        int col = validCols.get(rand.nextInt(validCols.size()));
        int row = getNextOpenRow(board, col);
        dropPiece(board, row, col, COMPUTER_PIECE);
        System.out.println("Computer " + COMPUTER_PIECE + " chose column " + (col + 1));
    }

    public static void dropPiece(char[][] board, int row, int col, char piece) {
        board[row][col] = piece;
    }

    public static boolean isValidLocation(char[][] board, int col) {
        return board[ROWS - 1][col] == EMPTY_SLOT;
    }

    public static int getNextOpenRow(char[][] board, int col) {
        for (int r = 0; r < ROWS; r++) {
            if (board[r][col] == EMPTY_SLOT) {
                return r;
            }
        }
        return -1;
    }

    public static boolean isBoardFull(char[][] board) {
        for (int c = 0; c < COLS; c++) {
            if (board[ROWS - 1][c] == EMPTY_SLOT) {
                return false;
            }
        }
        return true;
    }

    public static boolean checkWinner(char[][] board, char piece) {
        // Check horizontal win
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c <= COLS - 4; c++) {
                if (board[r][c] == piece && board[r][c+1] == piece && board[r][c+2] == piece && board[r][c+3] == piece) {
                    return true;
                }
            }
        }
        // Check vertical win
        for (int c = 0; c < COLS; c++) {
            for (int r = 0; r <= ROWS - 4; r++) {
                if (board[r][c] == piece && board[r+1][c] == piece && board[r+2][c] == piece && board[r+3][c] == piece) {
                    return true;
                }
            }
        }
        // Check positive diagonal win (\)
        for (int r = 0; r <= ROWS - 4; r++) {
            for (int c = 0; c <= COLS - 4; c++) {
                if (board[r][c] == piece && board[r+1][c+1] == piece && board[r+2][c+2] == piece && board[r+3][c+3] == piece) {
                    return true;
                }
            }
        }
        // Check negative diagonal win (/)
        for (int r = 3; r < ROWS; r++) {
            for (int c = 0; c <= COLS - 4; c++) {
                if (board[r][c] == piece && board[r-1][c+1] == piece && board[r-2][c+2] == piece && board[r-3][c+3] == piece) {
                    return true;
                }
            }
        }
        return false;
    }
}