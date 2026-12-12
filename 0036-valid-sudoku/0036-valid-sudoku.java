class Solution {
    public boolean isValidSudoku(char[][] board) {

        // Check rows
        for (int row = 0; row < 9; row++) {
            boolean[] seen = new boolean[9];

            for (int col = 0; col < 9; col++) {
                if (board[row][col] == '.') continue;

                int idx = board[row][col] - '1';

                if (seen[idx]) return false;

                seen[idx] = true;
            }
        }

        // Check columns
        for (int col = 0; col < 9; col++) {
            boolean[] seen = new boolean[9];

            for (int row = 0; row < 9; row++) {
                if (board[row][col] == '.') continue;

                int idx = board[row][col] - '1';

                if (seen[idx]) return false;

                seen[idx] = true;
            }
        }

        // Check 3×3 boxes
        for (int row = 0; row < 9; row += 3) {
            for (int col = 0; col < 9; col += 3) {

                boolean[] seen = new boolean[9];

                for (int i = row; i < row + 3; i++) {
                    for (int j = col; j < col + 3; j++) {

                        if (board[i][j] == '.') continue;

                        int idx = board[i][j] - '1';

                        if (seen[idx]) return false;

                        seen[idx] = true;
                    }
                }
            }
        }

        return true;
    }
}