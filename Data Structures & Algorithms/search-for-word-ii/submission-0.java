class Solution {
    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean endOfAWord;
        int index;
    }

    TrieNode root;
    List<String> foundWords = new ArrayList<>();

    public List<String> findWords(char[][] board, String[] words) {
        root = new TrieNode();
        for (int index = 0; index < words.length; index++) {
            insert(words[index], index);
        }

        boolean[][] visited = new boolean[board.length][board[0].length];
        for (int row = 0; row < board.length; row++) {
            for (int column = 0; column < board[row].length; column++) {
                if (root.children[board[row][column] - 'a'] != null) {
                    dfs(board, row, column, root.children[board[row][column] - 'a'], words,
                        visited);
                }
            }
        }

        return foundWords;
    }

    private void dfs(
        char[][] board, int row, int column, TrieNode node, String[] words, boolean[][] visited) {
        if (visited[row][column]) {
            return;
        }

        if (node.endOfAWord && node.index != -1) {
            foundWords.add(words[node.index]);
            node.index = -1;
        }

        Character right = (column + 1 <= visited[0].length - 1 && !visited[row][column + 1])
            ? board[row][column + 1]
            : null;
        Character down = (row + 1 <= visited.length - 1 && !visited[row + 1][column])
            ? board[row + 1][column]
            : null;
        Character left =
            (column - 1 >= 0 && !visited[row][column - 1]) ? board[row][column - 1] : null;
        Character up = (row - 1 >= 0 && !visited[row - 1][column]) ? board[row - 1][column] : null;

        for (int index = 0; index < node.children.length; index++) {
            if (node.children[index] != null) {
                if (right != null && right == 'a' + index) {
                    visited[row][column] = true;
                    dfs(board, row, column + 1, node.children[index], words, visited);
                    visited[row][column] = false;
                }

                if (down != null && down == 'a' + index) {
                    visited[row][column] = true;
                    dfs(board, row + 1, column, node.children[index], words, visited);
                    visited[row][column] = false;
                }

                if (left != null && left == 'a' + index) {
                    visited[row][column] = true;
                    dfs(board, row, column - 1, node.children[index], words, visited);
                    visited[row][column] = false;
                }

                if (up != null && up == 'a' + index) {
                    visited[row][column] = true;
                    dfs(board, row - 1, column, node.children[index], words, visited);
                    visited[row][column] = false;
                }
            }
        }
    }

    private void insert(String word, int inputIndex) {
        TrieNode current = root;
        TrieNode node;

        char letter;

        for (int index = 0; index < word.length(); index++) {
            letter = word.charAt(index);
            node = current.children[letter - 'a'];
            if (node == null) {
                node = new TrieNode();
            }
            current.children[letter - 'a'] = node;
            current = node;
        }

        current.endOfAWord = true;
        current.index = inputIndex;
    }
}
