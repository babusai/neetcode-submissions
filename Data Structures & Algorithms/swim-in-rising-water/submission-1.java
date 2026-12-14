class Solution {
    public int swimInWater(int[][] grid) {
        int[][] time = new int[grid.length][grid.length];

        for (int row = 0; row < grid.length; row++) {
            for (int column = 0; column < grid.length; column++) {
                time[row][column] = Integer.MAX_VALUE;
            }
        }

        Queue<int[]> priorityQueue = new PriorityQueue<>(Comparator.comparingInt(a -> a[2]));
        priorityQueue.offer(new int[] {0, 0, grid[0][0]});
        time[0][0] = grid[0][0];
        int[] current;
        int left;
        int right;
        int up;
        int down;
        while (!priorityQueue.isEmpty()) {
            current = priorityQueue.poll();
            left = current[1] - 1;
            right = current[1] + 1;
            up = current[0] - 1;
            down = current[0] + 1;

            if (left >= 0
                && Math.max(current[2], grid[current[0]][left]) < time[current[0]][left]) {
                time[current[0]][left] = Math.max(current[2], grid[current[0]][left]);
                priorityQueue.offer(new int[] {current[0], left, time[current[0]][left]});
            }

            if (right < grid.length
                && Math.max(current[2], grid[current[0]][right]) < time[current[0]][right]) {
                time[current[0]][right] = Math.max(current[2], grid[current[0]][right]);
                priorityQueue.offer(new int[] {current[0], right, time[current[0]][right]});
            }

            if (up >= 0 && Math.max(current[2], grid[up][current[1]]) < time[up][current[1]]) {
                time[up][current[1]] = Math.max(current[2], grid[up][current[1]]);
                priorityQueue.offer(new int[] {up, current[1], time[up][current[1]]});
            }

            if (down < grid.length
                && Math.max(current[2], grid[down][current[1]]) < time[down][current[1]]) {
                time[down][current[1]] = Math.max(current[2], grid[down][current[1]]);
                priorityQueue.offer(new int[] {down, current[1], time[down][current[1]]});
            }
        }

        return time[grid.length - 1][grid.length - 1];
    }
}
