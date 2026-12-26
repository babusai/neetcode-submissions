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

        int up = 0;
        if (row > 0 && matrix[row - 1][column] > current) {
            up = longestIncreasingPath(matrix, row - 1, column, dp);
        }

        int down = 0;
        if (row < matrix.length - 1 && matrix[row + 1][column] > current) {
            down = longestIncreasingPath(matrix, row + 1, column, dp);
        }

        int left = 0;
        if (column > 0 && matrix[row][column - 1] > current) {
            left = longestIncreasingPath(matrix, row, column - 1, dp);
        }

        int right = 0;
        if (column < matrix[row].length - 1 && matrix[row][column + 1] > current) {
            right = longestIncreasingPath(matrix, row, column + 1, dp);
        }

        dp[row][column] = 1 + Math.max(Math.max(up, down), Math.max(left, right));
        return dp[row][column];
    }
}
