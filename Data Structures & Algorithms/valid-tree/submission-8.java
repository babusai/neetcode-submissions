class Solution {
    public boolean validTree(int n, int[][] edges) {

        if(n == 1) {
            return true;
        }

        List<Integer>[] adjList = new ArrayList[n];

        for (int[] edge : edges) {
            if (adjList[edge[0]] == null) {
                adjList[edge[0]] = new ArrayList<Integer>();
            }
            if (adjList[edge[1]] == null) {
                adjList[edge[1]] = new ArrayList<Integer>();
            }
            adjList[edge[0]].add(edge[1]);
            adjList[edge[1]].add(edge[0]);
        }

        boolean[] visited = new boolean[n];
        if (!dfs(adjList, 0, -1, visited)) {
            return false;
        }

        for (boolean reached : visited) {
            if (!reached) {
                return false;
            }
        }

        return true;
    }

    private boolean dfs(List<Integer>[] adjList, int current, int parent, boolean[] visited) {
        // if (visited[current]) {
        //     return false;
        // }

        visited[current] = true;

        // if(adjList[current] == null) {
        //     return false;
        // }

        // if(adjList[current] != null) {
            for (Integer adjacent : adjList[current]) {
                if (adjacent != parent && (visited[adjacent] || !dfs(adjList, adjacent, current, visited))) {
                    // if (visited[adjacent] || !dfs(adjList, adjacent, current, visited)) {
                        return false;
                    // } 
                    // else if (!dfs(adjList, adjacent, current, visited)) {
                    //     return false;
                    // };
                }
            }
        // }

        return true;
    }
}
