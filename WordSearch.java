class WordSearch {
    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public boolean exist(char[][] board, String word) {
        int m = board.length;
        int n = board[0].length;

        // Optional pruning: ensure board has enough occurrences of each character in word
        if (!hasEnoughCharacters(board, word)) {
            return false;
        }

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (board[r][c] == word.charAt(0) && dfs(board, word, r, c, 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean dfs(char[][] board, String word, int r, int c, int index) {
        if (index == word.length() - 1) {
            return true;
        }

        char temp = board[r][c];
        board[r][c] = '#'; // Mark cell as visited

        for (int[] dir : DIRS) {
            int nr = r + dir[0];
            int nc = c + dir[1];

            if (nr >= 0 && nr < board.length && nc >= 0 && nc < board[0].length
                    && board[nr][nc] == word.charAt(index + 1)) {
                if (dfs(board, word, nr, nc, index + 1)) {
                    board[r][c] = temp;
                    return true;
                }
            }
        }

        board[r][c] = temp; // Restore original character on backtrack
        return false;
    }

    private boolean hasEnoughCharacters(char[][] board, String word) {
        int[] boardCount = new int[128];
        for (char[] row : board) {
            for (char ch : row) {
                boardCount[ch]++;
            }
        }

        int[] wordCount = new int[128];
        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            wordCount[ch]++;
            if (wordCount[ch] > boardCount[ch]) {
                return false;
            }
        }
        return true;
    }
}