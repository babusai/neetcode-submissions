class Solution {
    public int numIslands(char[][] grid) {
        boolean[][] visited = new boolean[grid.length][grid[0].length];

        int count = 0;
        for (int row = 0; row < grid.length; row++) {
            for (int column = 0; column < grid[row].length; column++) {
                if (grid[row][column] == '1' && !visited[row][column]) {
                    bfs(grid, row, column, visited);
                    count++;
                }
            }
        }

        return count;
    }

    private void bfs(char[][] grid, int row, int column, boolean[][] visited) {
        Queue<int[]> queue = new LinkedList<>();

        queue.offer(new int[] {row, column});
        visited[row][column] = true;

        int[] cell;

        int left;
        int right;

        int up;
        int down;

        while (!queue.isEmpty()) {
            cell = queue.poll();

            left = cell[1] - 1;
            right = cell[1] + 1;

            up = cell[0] - 1;
            down = cell[0] + 1;

            if (left >= 0 && grid[cell[0]][left] == '1' && !visited[cell[0]][left]) {
                visited[cell[0]][left] = true;
                queue.offer(new int[] {cell[0], left});
            }

            if (right < grid[cell[0]].length && grid[cell[0]][right] == '1'
                && !visited[cell[0]][right]) {
                visited[cell[0]][right] = true;
                queue.offer(new int[] {cell[0], right});
            }

            if (up >= 0 && grid[up][cell[1]] == '1' && !visited[up][cell[1]]) {
                visited[up][cell[1]] = true;
                queue.offer(new int[] {up, cell[1]});
            }

            if (down < grid.length && grid[down][cell[1]] == '1' && !visited[down][cell[1]]) {
                visited[down][cell[1]] = true;
                queue.offer(new int[] {down, cell[1]});
            }
        }
    }
}
