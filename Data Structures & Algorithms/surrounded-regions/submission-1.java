class Solution {
    public void solve(char[][] board) {
        if (board.length < 3 || board[0].length < 3) {
            return;
        }

        boolean[][] visited = new boolean[board.length][board[0].length];

        for (int column = 1; column < board[0].length - 1; column++) {
            if (board[0][column] == 'O') {
                dfs(board, 1, column, visited);
            }
        }

        for (int row = 1; row < board.length - 1; row++) {
            if (board[row][board[row].length - 1] == 'O') {
                dfs(board, row, board[row].length - 2, visited);
            }
        }

        for (int column = 1; column < board[board.length - 1].length - 1; column++) {
            if (board[board.length - 1][column] == 'O') {
                dfs(board, board.length - 2, column, visited);
            }
        }

        for (int row = 1; row < board.length - 1; row++) {
            if (board[row][0] == 'O') {
                dfs(board, row, 1, visited);
            }
        }

        for (int row = 1; row < board.length - 1; row++) {
            for (int column = 1; column < board[row].length - 1; column++) {
                if (board[row][column] == 'O') {
                    board[row][column] = 'X';
                } else if (board[row][column] == '#') {
                    board[row][column] = 'O';
                }
            }
        }
    }

    private void dfs(char[][] board, int row, int column, boolean[][] visited) {
        if (row < 1 || row > board.length - 2 || column < 1 || column > board[row].length - 2
            || visited[row][column]) {
            return;
        }

        visited[row][column] = true;

        if (board[row][column] == 'O') {
            board[row][column] = '#';
            dfs(board, row, column - 1, visited);
            dfs(board, row, column + 1, visited);
            dfs(board, row - 1, column, visited);
            dfs(board, row + 1, column, visited);
        }
    }
}
