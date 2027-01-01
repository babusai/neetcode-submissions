class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int left = 0;
        int rightRow = matrix.length - 1;
        int rightColumn = matrix[0].length - 1;

        List<Integer> spiralOrder = new ArrayList<>();

        while(left <= rightRow && left <= rightColumn) {

            // if(left == rightRow && left < rightColumn) {
            //     for(int column = left; column <= rightColumn; column++) {
            //         spiralOrder.add(matrix[left][column]);
            //     }                                
            //     break;
            // } else 
            if(left < rightRow && left == rightColumn) {
                for(int row = left; row <= rightRow; row++) {
                    spiralOrder.add(matrix[row][left]);
                }
                break;
            }

            for(int column = left; column <= rightColumn; column++) {
                spiralOrder.add(matrix[left][column]);
            }

            if(left == rightRow && left < rightColumn) {
                break;
            }

            for(int row = left + 1; row <= rightRow; row++) {
                spiralOrder.add(matrix[row][rightColumn]);
            }
            for(int column = rightColumn - 1; column >= left; column--) {
                spiralOrder.add(matrix[matrix.length - 1 - left][column]);
            }            
            for(int row = matrix.length - 2 - left; row > left; row--) {
                spiralOrder.add(matrix[row][left]);
            }
            left++;
            rightRow--;
            rightColumn--;
        }
        return spiralOrder;
    }
}
