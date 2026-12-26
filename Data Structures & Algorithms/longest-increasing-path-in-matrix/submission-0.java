class Solution {
    public int longestIncreasingPath(int[][] matrix) {
        int max = 0;
        Integer[][] dp = new Integer[matrix.length][matrix[0].length];
        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < matrix[row].length; column++) {
                max = Math.max(max, longestIncreasingPath(matrix, row, column, dp));
            }
        }
        return max;
    }

    private int longestIncreasingPath(int[][] matrix, int row, int column, Integer[][] dp) {
        if (dp[row][column] != null) {
            return dp[row][column];
        }

        int current = matrix[row][column];

        int up = 1;
        if (row > 0 && matrix[row - 1][column] > current) {
            up = 1 + longestIncreasingPath(matrix, row - 1, column, dp);
        }

        int down = 1;
        if (row < matrix.length - 1 && matrix[row + 1][column] > current) {
            down = 1 + longestIncreasingPath(matrix, row + 1, column, dp);
        }

        int left = 1;
        if (column > 0 && matrix[row][column - 1] > current) {
            left = 1 + longestIncreasingPath(matrix, row, column - 1, dp);
        }

        int right = 1;
        if (column < matrix[row].length - 1 && matrix[row][column + 1] > current) {
            right = 1 + longestIncreasingPath(matrix, row, column + 1, dp);
        }

        dp[row][column] = Math.max(Math.max(up, down), Math.max(left, right));
        return dp[row][column];
    }
}
