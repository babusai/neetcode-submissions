class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        Set<Cell> pacific = new HashSet<>();
        for (int row = heights.length - 1; row > 0; row--) {
            bfs(heights, row, 0, pacific);
        }

        for (int column = 0; column < heights[0].length; column++) {
            bfs(heights, 0, column, pacific);
        }

        Set<Cell> atlantic = new HashSet<>();
        for (int column = 0; column < heights[0].length; column++) {
            bfs(heights, heights.length - 1, column, atlantic);
        }

        for (int row = heights.length - 2; row >= 0; row--) {
            bfs(heights, row, heights[row].length - 1, atlantic);
        }

        Cell cell;
        List<List<Integer>> pacificAndAtlantic = new ArrayList<>();
        List<Integer> entry;
        for (int row = 0; row < heights.length; row++) {
            for (int column = 0; column < heights[row].length; column++) {
                cell = new Cell(row, column);
                if (pacific.contains(cell) && atlantic.contains(cell)) {
                    entry = new ArrayList<>();
                    entry.add(row);
                    entry.add(column);
                    pacificAndAtlantic.add(entry);
                }
            }
        }

        return pacificAndAtlantic;
    }

    record Cell(int row, int column) {}
    ;

    private void bfs(int[][] heights, int row, int column, Set<Cell> cells) {
        boolean[][] visited = new boolean[heights.length][heights[0].length];
        visited[row][column] = true;

        Queue<Cell> queue = new LinkedList<>();
        queue.offer(new Cell(row, column));

        cells.add(new Cell(row, column));

        Cell cell;
        Cell next;

        int left;
        int right;
        int up;
        int down;

        while (!queue.isEmpty()) {
            cell = queue.poll();

            left = cell.column - 1;
            right = cell.column + 1;
            up = cell.row - 1;
            down = cell.row + 1;

            if (left >= 0 && !visited[cell.row][left]
                && heights[cell.row][left] >= heights[cell.row][cell.column]) {
                visited[cell.row][left] = true;
                next = new Cell(cell.row, left);
                cells.add(next);
                queue.offer(next);
            }

            if (right < heights[row].length && !visited[cell.row][right]
                && heights[cell.row][right] >= heights[cell.row][cell.column]) {
                visited[cell.row][right] = true;
                next = new Cell(cell.row, right);
                cells.add(next);
                queue.offer(next);
            }

            if (up >= 0 && !visited[up][cell.column]
                && heights[up][cell.column] >= heights[cell.row][cell.column]) {
                visited[up][cell.column] = true;
                next = new Cell(up, cell.column);
                cells.add(next);
                queue.offer(next);
            }

            if (down < heights.length && !visited[down][cell.column]
                && heights[down][cell.column] >= heights[cell.row][cell.column]) {
                visited[down][cell.column] = true;
                next = new Cell(down, cell.column);
                cells.add(next);
                queue.offer(next);
            }
        }
    }
}
