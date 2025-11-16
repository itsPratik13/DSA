import java.rmi.MarshalException;

public class BacktrackingQs {

    /* N Queens */

    static int queens(boolean[][] board, int row) {
        if (row == board.length) {
            display(board);
            System.out.println();
            return 1;
        }
        int count = 0;
        // placing the queen and checking for every row and column
        for (int col = 0; col < board.length; col++) {
            if (isSafe(board, row, col)) {
                board[row][col] = true;
                count = count + queens(board, row + 1);
                board[row][col] = false;

            }

        }
        return count;

    }

    private static boolean isSafe(boolean[][] board, int row, int col) {
        // check vertical
        for (int i = 0; i < row; i++) {
            if (board[i][col]) {
                return false;
            }
        }
        // diagonal left
        int maxleft = Math.min(row, col);
        for (int i = 1; i <= maxleft; i++) {
            if (board[row - i][col - i]) {
                return false;
            }
        }
        // diagonal right
        int maxright = Math.min(row, board.length - col - 1);
        for (int i = 1; i <= maxright; i++) {
            if (board[row - i][col + i]) {
                return false;
            }
        }
        return true;

    }

    private static void display(boolean[][] board) {
        for (boolean[] row : board) {
            for (boolean element : row) {
                if (element == true) {
                    System.out.print("Q");
                } else {
                    System.out.print(".");
                }

            }
            System.out.println();
        }
    }

    private static void displayknights(boolean[][] board) {
        for (boolean[] row : board) {
            for (boolean element : row) {
                if (element == true) {
                    System.out.print("K");
                } else {
                    System.out.print(".");
                }
            }
            System.out.println();
        }
    }
    /* */

    /* N knights */

    /* */
    public static void main(String[] args) {
        int n = 2;
        boolean[][] board = new boolean[n][n];

    }

}