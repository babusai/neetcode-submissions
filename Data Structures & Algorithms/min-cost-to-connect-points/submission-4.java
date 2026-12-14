class Solution {
    public int minCostConnectPoints(int[][] points) {
        int[] current;
        int node;

        int distance;
        int minCost = 0;

        boolean[] visited = new boolean[points.length];

        Queue<int[]> priorityQueue = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        priorityQueue.offer(new int[]{0, 0});

        while (!priorityQueue.isEmpty()) {
            current = priorityQueue.poll();
            node = current[1];
            if (!visited[node]) {
                visited[node] = true;
                minCost += current[0];

                for (int index = 0; index < points.length; index++) {
                    if (!visited[index]) {
                        distance = Math.abs(points[node][0] - points[index][0]) + Math.abs(points[node][1] - points[index][1]);
                        priorityQueue.offer(new int[]{distance, index});
                    }
                }
            }
        }
        return minCost;
    }
}
