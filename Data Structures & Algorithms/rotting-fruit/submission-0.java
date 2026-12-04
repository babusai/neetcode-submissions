class Solution {
    public int orangesRotting(int[][] grid) {
        Deque<int[]> rottenOranges = new ArrayDeque<>();
        int freshFruitCount = 0;
        for (int row = 0; row < grid.length; row++) {
            for (int column = 0; column < grid[row].length; column++) {
                if (grid[row][column] == 2) {
                    rottenOranges.offer(new int[] {row, column});
                } else if (grid[row][column] == 1) {
                    freshFruitCount++;
                }
            }
        }

        int[] cellIndices;
        int count = 0;
        while (!rottenOranges.isEmpty()) {
            for (int size = rottenOranges.size(); size > 0; size--) {
                cellIndices = rottenOranges.poll();
                if (cellIndices[0] > 0 && grid[cellIndices[0] - 1][cellIndices[1]] == 1) {
                    grid[cellIndices[0] - 1][cellIndices[1]] = 2;
                    rottenOranges.offer(new int[] {cellIndices[0] - 1, cellIndices[1]});
                    freshFruitCount--;
                }

                if (cellIndices[0] < grid.length - 1
                    && grid[cellIndices[0] + 1][cellIndices[1]] == 1) {
                    grid[cellIndices[0] + 1][cellIndices[1]] = 2;
                    rottenOranges.offer(new int[] {cellIndices[0] + 1, cellIndices[1]});
                    freshFruitCount--;
                }

                if (cellIndices[1] > 0 && grid[cellIndices[0]][cellIndices[1] - 1] == 1) {
                    grid[cellIndices[0]][cellIndices[1] - 1] = 2;
                    rottenOranges.offer(new int[] {cellIndices[0], cellIndices[1] - 1});
                    freshFruitCount--;
                }

                if (cellIndices[1] < grid[0].length - 1
                    && grid[cellIndices[0]][cellIndices[1] + 1] == 1) {
                    grid[cellIndices[0]][cellIndices[1] + 1] = 2;
                    rottenOranges.offer(new int[] {cellIndices[0], cellIndices[1] + 1});
                    freshFruitCount--;
                }
            }
            if (!rottenOranges.isEmpty()) {
                count++;
            }
        }
        return freshFruitCount == 0 ? count : -1;
    }
}
