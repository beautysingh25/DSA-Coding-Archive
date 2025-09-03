// public package backtracking;

/* Place N queens on an N*N chessboard such that no 2 queens can attack
 *  each other.
 */

public class Nqueens {
    public static boolean isSafe(char board[][], int row, int col) {
        // top
        for (int i = row - 1; i >= 0; i--) {
            if (board[i][col] == 'Q') {
                return false;
            }
        }
        //left digonal
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 'Q') {
                return false;
            }
        }
        //right digonal
        for (int i = row - 1, j = col + 1; i >= 0 && j < board.length; i--, j++) {
            if (board[i][j] == 'Q') {
                return false;
            }
        }
        return true;

    }
    public static void n_queen(char board[][], int row) {
        if (row == board.length) {
            printBoard(board);
            return;
        }

        // recursion
        // each column
        for (int j = 0; j < board.length; j++) {
            if (isSafe(board, row, j)) {
                board[row][j] = 'Q';
                n_queen(board, row + 1); //call next row
                board[row][j] = '.'; // backtracking
            }
        }
    }
    public static void printBoard(char board[][]) {
        System.out.println("------- Chess Board -------");
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }
    static int count = 0;
   public static void main(String[] args) {
    int n = 4;
    char board[][] = new char[n][n];
    for (int i = 0; i < board.length; i++) {
        for (int j = 0; j < board.length; j++) {
            board[i][j] = '.';
        }
    }
    n_queen(board, 0);
   }
}