class Solution {
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        int limit = n / 2;
        
        int swap;
        for (int row = 0; row < limit; row++) {
            for (int column = 0; column < n; column++) {
                swap = matrix[row][column];
                matrix[row][column] = matrix[n - 1 - row][column];
                matrix[n - 1 - row][column] = swap;
            }
        }

        for (int row = 0, columnStart = 1; row < n - 1; row++, columnStart++) {
            for (int column = columnStart; column < n; column++) {
                swap = matrix[row][column];
                matrix[row][column] = matrix[column][row];
                matrix[column][row] = swap;
            }
        }
    }
}
