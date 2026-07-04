import java.util.Scanner;

public class MiniProject{

    static char[][] board = new char[6][7];

    public static void main(String[] args) {

        char player;
        char choice = 'y';

        try (Scanner sc = new Scanner(System.in)) {

            while (choice == 'y' || choice == 'Y') {

            // Fill the board
            for (int i = 0; i < 6; i++) {
                for (int j = 0; j < 7; j++) {
                    board[i][j] = '.';
                }
            }

            int moves = 0;
            boolean win = false;
            player = 'X';

            while (!win && moves < 42) {

                // Display Board
                System.out.println();
                for (int i = 0; i < 6; i++) {
                    for (int j = 0; j < 7; j++) {
                        System.out.print(board[i][j] + " ");
                    }
                    System.out.println();
                }

                System.out.println("1 2 3 4 5 6 7");
                System.out.print("Player " + player + " Enter Column: ");

                int col = sc.nextInt();

                if (col < 1 || col > 7) {
                    System.out.println("Invalid Column!");
                    continue;
                }

                col = col - 1;

                boolean placed = false;

                for (int row = 5; row >= 0; row--) {

                    if (board[row][col] == '.') {
                        board[row][col] = player;
                        placed = true;
                        moves++;
                        break;
                    }
                }

                if (!placed) {
                    System.out.println("Column is Full!");
                    continue;
                }

                if (checkWin(player)) {

                    System.out.println();
                    for (int i = 0; i < 6; i++) {
                        for (int j = 0; j < 7; j++) {
                            System.out.print(board[i][j] + " ");
                        }
                        System.out.println();
                    }

                    System.out.println("Player " + player + " Wins!");
                    win = true;
                }

                if (!win) {

                    if (player == 'X') {
                        player = 'O';
                    } else {
                        player = 'X';
                    }
                }
            }

            if (!win) {
                System.out.println("Match Draw!");
            }

            System.out.print("Play Again? (y/n): ");
            choice = sc.next().charAt(0);
        }

        }

        System.out.println("Thank You!");
    }

    static boolean checkWin(char p) {

        // Horizontal
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 4; j++) {

                if (board[i][j] == p &&
                    board[i][j + 1] == p &&
                    board[i][j + 2] == p &&
                    board[i][j + 3] == p) {

                    return true;
                }
            }
        }

        // Vertical
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 7; j++) {

                if (board[i][j] == p &&
                    board[i + 1][j] == p &&
                    board[i + 2][j] == p &&
                    board[i + 3][j] == p) {

                    return true;
                }
            }
        }

        // Diagonal Down
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {

                if (board[i][j] == p &&
                    board[i + 1][j + 1] == p &&
                    board[i + 2][j + 2] == p &&
                    board[i + 3][j + 3] == p) {

                    return true;
                }
            }
        }

        // Diagonal Up
        for (int i = 3; i < 6; i++) {
            for (int j = 0; j < 4; j++) {

                if (board[i][j] == p &&
                    board[i - 1][j + 1] == p &&
                    board[i - 2][j + 2] == p &&
                    board[i - 3][j + 3] == p) {

                    return true;
                }
            }
        }

        return false;
    }
}