// 79. Word Search
// Difficulty: Medium
// Topics: Array, String, Backtracking, Depth-First Search, Matrix
// Problem: https://leetcode.com/problems/word-search/

class Solution {
    public boolean exist(char[][] board, String word) {
        int m = board.length;
        int n = board[0].length;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (board[i][j] == word.charAt(0)) {
                    if (find(board, i, j, 0, word)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean find(char[][] board, int i, int j,
                         int k, String word) {

        if (k == word.length()) {
            return true;
        }

        if (i < 0 || j < 0 ||
            i >= board.length || j >= board[0].length ||
            board[i][j] != word.charAt(k)) {
            return false;
        }

        char temp = board[i][j];
        board[i][j] = '#';

        boolean found =
            find(board, i - 1, j, k + 1, word) ||
            find(board, i + 1, j, k + 1, word) ||
            find(board, i, j - 1, k + 1, word) ||
            find(board, i, j + 1, k + 1, word);

        board[i][j] = temp;

        return found;
    }
}
