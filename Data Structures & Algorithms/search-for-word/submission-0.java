class Solution {
    public boolean exist(char[][] board, String word) {
        char first = word.charAt(0);
        boolean[][] visited = new boolean[board.length][board[0].length];
        for (int row = 0; row < board.length; row++) {
            for (int column = 0; column < board[row].length; column++) {
                if (board[row][column] == first) {
                    if (exist(board, word, row, column, visited)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private boolean exist(char[][] board, String word, int row, int column, boolean[][] visited) {
        if (word.isEmpty()) {
            return true;
        }

        if (row < 0 || row == board.length || column < 0 || column == board[0].length
            || visited[row][column]) {
            return false;
        }

        char letter = word.charAt(0);
        if (letter != board[row][column]) {
            return false;
        }

        int leftColumn = column - 1;
        int rightColumn = column + 1;
        int upRow = row - 1;
        int downRow = row + 1;

        visited[row][column] = true;
        boolean exist = exist(board, word.substring(1), row, rightColumn, visited)
            || exist(board, word.substring(1), row, leftColumn, visited)
            || exist(board, word.substring(1), upRow, column, visited)
            || exist(board, word.substring(1), downRow, column, visited);
        visited[row][column] = false;

        return exist;
    }
}
