class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        int[] parent = new int[edges.length + 1];
        int[] size = new int[edges.length + 1];

        for (int index = 1; index <= edges.length; index++) {
            parent[index] = index;
            size[index] = 1;
        }

        int[] redundantConnection = null;
        int fromParent;
        int toParent;

        int[] temp;
        for (int[] edge : edges) {
            fromParent = findUltimateParent(edge[0], parent);
            toParent = findUltimateParent(edge[1], parent);
            temp = unionBySize(edge, fromParent, toParent, parent, size);
            if (temp.length == 2) {
                redundantConnection = temp;
            }
        }

        return redundantConnection;
    }

    private int[] unionBySize(int[] edge, int fromParent, int toParent, int[] parent, int[] size) {
        if (fromParent == toParent) {
            return edge;
        }
        if (size[fromParent] < size[toParent]) {
            parent[fromParent] = toParent;
            size[toParent] += size[fromParent];
        } else {
            parent[toParent] = fromParent;
            size[fromParent] += size[toParent];
        }
        return new int[0];
    }

    private int findUltimateParent(int number, int[] parent) {
        if (number == parent[number]) {
            return number;
        }
        parent[number] = findUltimateParent(parent[number], parent);
        return parent[number];
    }
}
