class SudokuSolver {
    private boolean[][] rows = new boolean[9][9];
    private boolean[][] cols = new boolean[9][9];
    private boolean[][] boxes = new boolean[9][9];

    public void solveSudoku(char[][] board) {
        // Initialize constraints from pre-filled cells
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] != '.') {
                    int digit = board[r][c] - '1';
                    int boxIdx = (r / 3) * 3 + (c / 3);
                    rows[r][digit] = true;
                    cols[c][digit] = true;
                    boxes[boxIdx][digit] = true;
                }
            }
        }

        backtrack(board, 0, 0);
    }

    private boolean backtrack(char[][] board, int r, int c) {
        if (r == 9) {
            return true; // All rows filled validly
        }

        // Compute next cell coordinates (row-major order)
        int nextR = (c == 8) ? r + 1 : r;
        int nextC = (c == 8) ? 0 : c + 1;

        if (board[r][c] != '.') {
            return backtrack(board, nextR, nextC);
        }

        int boxIdx = (r / 3) * 3 + (c / 3);
        for (int digit = 0; digit < 9; digit++) {
            if (!rows[r][digit] && !cols[c][digit] && !boxes[boxIdx][digit]) {
                // Place digit and mark constraints
                board[r][c] = (char) ('1' + digit);
                rows[r][digit] = true;
                cols[c][digit] = true;
                boxes[boxIdx][digit] = true;

                if (backtrack(board, nextR, nextC)) {
                    return true;
                }

                // Undo placement on backtrack
                board[r][c] = '.';
                rows[r][digit] = false;
                cols[c][digit] = false;
                boxes[boxIdx][digit] = false;
            }
        }

        return false;
    }
}