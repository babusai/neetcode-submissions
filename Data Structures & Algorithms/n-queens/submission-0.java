class Solution {
    private List<List<String>> nQueens = new ArrayList<>();
    private String defaultRow;

    public List<List<String>> solveNQueens(int n) {
        StringBuilder defaultRowBuilder = new StringBuilder();
        for (int i = 0; i < n; i++) {
            defaultRowBuilder.append(".");
        }
        defaultRow = defaultRowBuilder.toString();
        solveNQueens(n, 0, new ArrayList<>());
        return nQueens;
    }

    private void solveNQueens(int n, int row, List<String> rows) {
        if (row == n) {
            nQueens.add(new ArrayList<>(rows));
            return;
        }

        for (int column = 0; column < n; column++) {
            if (isSafe(row, column, rows, n)) {
                rows.add(defaultRow.substring(0, column) + "Q" + defaultRow.substring(column + 1));
                solveNQueens(n, row + 1, rows);
                rows.removeLast();
            }
        }
    }

    private boolean isSafe(int row, int column, List<String> rows, int n) {
        for (int start = row - 1; start >= 0; start--) {
            if ('Q' == rows.get(start).charAt(column)) {
                return false;
            }
        }

        for (int r = row - 1, c = column - 1; r >= 0 && c >= 0; r--, c--) {
            if ('Q' == rows.get(r).charAt(c)) {
                return false;
            }
        }

        for (int r = row - 1, c = column + 1; r >= 0 && c < n; r--, c++) {
            if ('Q' == rows.get(r).charAt(c)) {
                return false;
            }
        }

        return true;
    }
}
