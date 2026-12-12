class Solution {
    record Edge(int target, int time) {}
    ;

    public int networkDelayTime(int[][] times, int n, int k) {
        List<Edge>[] adjList = new ArrayList[n + 1];

        for(int index = 1; index <= n; index++) {
            adjList[index] = new ArrayList<>();
        }

        for (int[] time : times) {
            // if (adjList[time[0]] == null) {
            //     adjList[time[0]] = new ArrayList<>();
            // }
            adjList[time[0]].add(new Edge(time[1], time[2]));
        }

        int[] shortestTime = new int[n + 1];
        for (int index = 1; index <= n; index++) {
            shortestTime[index] = Integer.MAX_VALUE;
        }

        Queue<Edge> priorityQueue = new PriorityQueue<>((a, b) -> Integer.compare(a.time, b.time));
        priorityQueue.offer(new Edge(k, 0));
        shortestTime[k] = 0;

        Edge current;
        while (!priorityQueue.isEmpty()) {
            current = priorityQueue.poll();

            // if (adjList[current.target] != null) {
                for (Edge neighbor : adjList[current.target]) {
                    if (current.time + neighbor.time < shortestTime[neighbor.target]) {
                        shortestTime[neighbor.target] = current.time + neighbor.time;
                        priorityQueue.offer(
                            new Edge(neighbor.target, shortestTime[neighbor.target]));
                    }
                }
            // }
        }

        int max = 0;

        for (int index = 1; index <= n; index++) {
            if (shortestTime[index] == Integer.MAX_VALUE) {
                return -1;
            }
            max = Math.max(max, shortestTime[index]);
        }

        return max;
    }
}
