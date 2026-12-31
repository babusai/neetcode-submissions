class Solution {
    public void setZeroes(int[][] matrix) {
        boolean firstRow = false;

        if (matrix[0][0] != 0) {
            for (int column = 1; column < matrix[0].length; column++) {
                if (matrix[0][column] == 0) {
                    firstRow = true;
                    break;
                }
            }

            for (int row = 1; row < matrix.length; row++) {
                if (matrix[row][0] == 0) {
                    matrix[0][0] = 0;
                    break;
                }
            }

        } else {
            firstRow = true;
        }

        for (int row = 1; row < matrix.length; row++) {
            for (int column = 1; column < matrix[row].length; column++) {
                if (matrix[row][column] == 0) {
                    matrix[0][column] = 0;
                    matrix[row][0] = 0;
                }
            }
        }

        for (int row = 1; row < matrix.length; row++) {
            for (int column = 1; column < matrix[row].length; column++) {
                if (matrix[0][column] == 0 || matrix[row][0] == 0) {
                    matrix[row][column] = 0;
                }
            }
        }

        if (matrix[0][0] == 0) {
            for (int row = 1; row < matrix.length; row++) {
                matrix[row][0] = 0;
            }
        }

        if (firstRow) {
            for (int column = 0; column < matrix[0].length; column++) {
                matrix[0][column] = 0;
            }
        }        
    }
}
