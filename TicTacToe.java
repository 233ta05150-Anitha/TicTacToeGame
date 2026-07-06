import java.util.Scanner;

public class TicTacToe {

    static char[][] board = {
            {'1', '2', '3'},
            {'4', '5', '6'},
            {'7', '8', '9'}
    };

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char player = 'X';
        int moves = 0;

        while (true) {

            printBoard();

            System.out.print("Player " + player + ", enter position (1-9): ");

            int pos = sc.nextInt();

            if (pos < 1 || pos > 9) {
                System.out.println("Enter a number between 1 and 9.");
                continue;
            }

            if (!placeMark(pos, player)) {
                System.out.println("Position already taken! Try again.");
                continue;
            }

            moves++;

            if (checkWinner()) {
                printBoard();
                System.out.println("🎉 Player " + player + " Wins!");
                break;
            }

            if (moves == 9) {
                printBoard();
                System.out.println("🤝 Game Draw!");
                break;
            }

            player = (player == 'X') ? 'O' : 'X';
        }

        sc.close();
    }

    static void printBoard() {

        System.out.println();

        for (int i = 0; i < 3; i++) {

            System.out.print(" ");

            for (int j = 0; j < 3; j++) {

                System.out.print(board[i][j]);

                if (j < 2) {
                    System.out.print(" | ");
                }
            }

            System.out.println();

            if (i < 2) {
                System.out.println("-----------");
            }
        }

        System.out.println();
    }

    static boolean placeMark(int pos, char player) {

        switch (pos) {

            case 1:
                if (board[0][0] == '1') {
                    board[0][0] = player;
                    return true;
                }
                break;

            case 2:
                if (board[0][1] == '2') {
                    board[0][1] = player;
                    return true;
                }
                break;

            case 3:
                if (board[0][2] == '3') {
                    board[0][2] = player;
                    return true;
                }
                break;

            case 4:
                if (board[1][0] == '4') {
                    board[1][0] = player;
                    return true;
                }
                break;

            case 5:
                if (board[1][1] == '5') {
                    board[1][1] = player;
                    return true;
                }
                break;

            case 6:
                if (board[1][2] == '6') {
                    board[1][2] = player;
                    return true;
                }
                break;

            case 7:
                if (board[2][0] == '7') {
                    board[2][0] = player;
                    return true;
                }
                break;

            case 8:
                if (board[2][1] == '8') {
                    board[2][1] = player;
                    return true;
                }
                break;

            case 9:
                if (board[2][2] == '9') {
                    board[2][2] = player;
                    return true;
                }
                break;
        }

        return false;
    }

    static boolean checkWinner() {

        // Rows
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == board[i][1] &&
                board[i][1] == board[i][2]) {
                return true;
            }
        }

        // Columns
        for (int i = 0; i < 3; i++) {
            if (board[0][i] == board[1][i] &&
                board[1][i] == board[2][i]) {
                return true;
            }
        }

        // Diagonals
        if (board[0][0] == board[1][1] &&
            board[1][1] == board[2][2]) {
            return true;
        }

        if (board[0][2] == board[1][1] &&
            board[1][1] == board[2][0]) {
            return true;
        }

        return false;
    }
}