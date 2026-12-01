import java.util.*;

class Solution {

    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        String word;
    }

    List<String> result = new ArrayList<>();

    public List<String> findWords(char[][] board, String[] words) {

        TrieNode root = new TrieNode();

        // Build Trie
        for (String word : words) {
            insert(root, word);
        }

        int m = board.length;
        int n = board[0].length;

        // Start DFS from every cell
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                dfs(board, i, j, root);
            }
        }

        return result;
    }

    private void insert(TrieNode root, String word) {

        TrieNode curr = root;

        for (char c : word.toCharArray()) {

            int index = c - 'a';

            if (curr.children[index] == null) {
                curr.children[index] = new TrieNode();
            }

            curr = curr.children[index];
        }

        curr.word = word;
    }

    private void dfs(char[][] board, int row, int col,
                     TrieNode node) {

        char ch = board[row][col];

        // Already visited or no matching Trie path
        if (ch == '#' || node.children[ch - 'a'] == null) {
            return;
        }

        node = node.children[ch - 'a'];

        // Found a complete word
        if (node.word != null) {
            result.add(node.word);

            // Avoid duplicate results
            node.word = null;
        }

        // Mark current cell visited
        board[row][col] = '#';

        int m = board.length;
        int n = board[0].length;

        // Explore four directions

        // Up
        if (row > 0) {
            dfs(board, row - 1, col, node);
        }

        // Down
        if (row < m - 1) {
            dfs(board, row + 1, col, node);
        }

        // Left
        if (col > 0) {
            dfs(board, row, col - 1, node);
        }

        // Right
        if (col < n - 1) {
            dfs(board, row, col + 1, node);
        }

        // Backtracking: restore original character
        board[row][col] = ch;
    }
}