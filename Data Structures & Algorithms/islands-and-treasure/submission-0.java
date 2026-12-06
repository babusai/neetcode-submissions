class Solution {
    public void islandsAndTreasure(int[][] grid) {
        for (int row = 0; row < grid.length; row++) {
            for (int column = 0; column < grid[row].length; column++) {
                if (grid[row][column] == 0) {
                    bfs(grid, row, column);
                }
            }
        }
    }

    private void bfs(int[][] grid, int row, int column) {
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[] {row, column});

        int[] cell;

        int left;
        int right;
        int up;
        int down;

        int distance = 1;

        while (!queue.isEmpty()) {
            for (int count = queue.size(); count > 0; count--) {
                cell = queue.poll();

                left = cell[1] - 1;
                right = cell[1] + 1;
                up = cell[0] - 1;
                down = cell[0] + 1;

                if (left >= 0 && grid[cell[0]][left] != -1 && grid[cell[0]][left] != 0
                    && distance < grid[cell[0]][left]) {
                    grid[cell[0]][left] = distance;
                    queue.offer(new int[] {cell[0], left});
                }

                if (right < grid[cell[0]].length && grid[cell[0]][right] != -1
                    && grid[cell[0]][right] != 0 && distance < grid[cell[0]][right]) {
                    grid[cell[0]][right] = distance;
                    queue.offer(new int[] {cell[0], right});
                }

                if (up >= 0 && grid[up][cell[1]] != -1 && grid[up][cell[1]] != 0
                    && distance < grid[up][cell[1]]) {
                    grid[up][cell[1]] = distance;
                    queue.offer(new int[] {up, cell[1]});
                }

                if (down < grid.length && grid[down][cell[1]] != -1 && grid[down][cell[1]] != 0
                    && distance < grid[down][cell[1]]) {
                    grid[down][cell[1]] = distance;
                    queue.offer(new int[] {down, cell[1]});
                }
            }

            distance++;
        }
    }
}
