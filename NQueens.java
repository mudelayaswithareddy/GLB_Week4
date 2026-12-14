import java.util.*;

class NQueens {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> res = new ArrayList<>();
        char[][] board = new char[n][n];
        for (char[] row : board) Arrays.fill(row, '.');

        boolean[] cols = new boolean[n];
        boolean[] mainDiag = new boolean[2 * n - 1]; // row - col + n - 1
        boolean[] antiDiag = new boolean[2 * n - 1]; // row + col

        backtrack(0, n, board, cols, mainDiag, antiDiag, res);
        return res;
    }

    private void backtrack(int row, int n, char[][] board, boolean[] cols,
                             boolean[] mainDiag, boolean[] antiDiag, List<List<String>> res) {
        if (row == n) {
            List<String> config = new ArrayList<>();
            for (char[] r : board) config.add(new String(r));
            res.add(config);
            return;
        }

        for (int col = 0; col < n; col++) {
            int d1 = row - col + n - 1;
            int d2 = row + col;
            if (cols[col] || mainDiag[d1] || antiDiag[d2]) continue;

            board[row][col] = 'Q';
            cols[col] = mainDiag[d1] = antiDiag[d2] = true;

            backtrack(row + 1, n, board, cols, mainDiag, antiDiag, res);

            board[row][col] = '.';
            cols[col] = mainDiag[d1] = antiDiag[d2] = false;
        }
    }
}