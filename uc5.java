public class MoveValidation {

    // Method to check if move is valid
    public static boolean isValidMove(char[][] board, int row, int column) {

        // Check if row and column are within range
        if (row < 0 || row > 2 || column < 0 || column > 2) {
            return false;
        }

        // Check if cell is empty
        if (board[row][column] != '-') {
            return false;
        }

        return true;
    }

    public static void main(String[] args) {

        char[][] board = {
            {'X', '-', 'O'},
            {'-', 'X', '-'},
            {'O', '-', '-'}
        };

        int row = 1;
        int column = 0;

        if (isValidMove(board, row, column)) {
            System.out.println("Valid Move");
        } else {
            System.out.println("Invalid Move");
        }
    }
}
