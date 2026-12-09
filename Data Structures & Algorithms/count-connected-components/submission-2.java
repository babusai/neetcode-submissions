class Solution {
    public int countComponents(int n, int[][] edges) {
        List<Integer>[] adjList = new ArrayList[n];

        for (int[] edge : edges) {
            if (adjList[edge[0]] == null) {
                adjList[edge[0]] = new ArrayList<>();
            }
            if (adjList[edge[1]] == null) {
                adjList[edge[1]] = new ArrayList<>();
            }
            adjList[edge[0]].add(edge[1]);
            adjList[edge[1]].add(edge[0]);
        }

        int count = 0;

        boolean[] visited = new boolean[n];
        for (int index = 0; index < n; index++) {
            if (dfs(adjList, index, -1, visited)) {
                count++;
            }
        }

        return count;
    }

    private boolean dfs(List<Integer>[] adjList, int index, int parent, boolean[] visited) {
        if (visited[index]) {
            return false;
        }

        visited[index] = true;

        if(adjList[index] == null) {
            return true;
        }

        int count = 0;
        if (adjList[index] != null) {
            for (Integer adjacent : adjList[index]) {
                if (parent != adjacent && !dfs(adjList, adjacent, index, visited)) {
                    count++;
                }
            }
        }

        return count == adjList[index].size();
    }
}
