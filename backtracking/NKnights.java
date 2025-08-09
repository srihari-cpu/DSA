package backtracking;

public class NKnights {
    public static void main(String[] args) {
        int n = 4;
        boolean[][] board = new boolean[n][n];
        knights(board, 0, 0, n);  // Starting the knight placement from the top-left corner
    }

    public static void knights(boolean[][] board, int row, int col, int knight) {
        // Base case: If all knights have been placed, display the board
        if (knight == 0) {
            display(board);
            System.out.println();
            return;
        }

        // If we've reached the end of the board
        if (row == board.length) {
            return;
        }

        // Move to the next row when column exceeds board length
        if (col == board.length) {
            knights(board, row + 1, 0, knight);
            return;
        }

        // Try placing a knight at (row, col)
        if (isSafe(board, row, col)) {
            board[row][col] = true;  // Place the knight
            knights(board, row, col + 1, knight - 1);  // Recur with the next position
            board[row][col] = false;  // Backtrack (remove the knight)
        }

        // Try placing a knight at the next position without placing a knight at (row, col)
        knights(board, row, col + 1, knight);
    }

    private static boolean isSafe(boolean[][] board, int row, int col) {
        // Check all 8 possible positions where a knight can attack
        if (isValid(board, row - 2, col - 1) && board[row - 2][col - 1]) {
            return false;
        }
        if (isValid(board, row - 2, col + 1) && board[row - 2][col + 1]) {
            return false;
        }
        if (isValid(board, row - 1, col + 2) && board[row - 1][col + 2]) {
            return false;
        }
        if (isValid(board, row - 1, col - 2) && board[row - 1][col - 2]) {
            return false;
        }
        return true;
    }

    private static boolean isValid(boolean[][] board, int row, int col) {
        // Check if the position is within the board's boundaries
        return row >= 0 && row < board.length && col >= 0 && col < board.length;
    }

    public static void display(boolean[][] board) {
        // Display the board with knights (K) and empty spaces (X)
        for (boolean[] b : board) {
            for (boolean a : b) {
                System.out.print(a ? "K" : "X");
            }
            System.out.println();
        }
    }
}
