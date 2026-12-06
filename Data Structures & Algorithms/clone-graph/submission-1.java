/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
        if (node == null) {
            return null;
        }

        return dfs(node, null, new HashMap<>());
    }

    private Node dfs(Node current, Node parent, Map<Node, Node> visited) {
        if (visited.containsKey(current)) {
            visited.get(current).neighbors.add(visited.get(parent));
            return visited.get(current);
        }

        Node cloned = new Node(current.val);
        visited.put(current, cloned);
        List<Node> clonedNeighbors = cloned.neighbors;
        for (Node neighbor : current.neighbors) {
            if (neighbor != parent) {
                if(visited.containsKey(neighbor)) {
                    clonedNeighbors.add(visited.get(neighbor));    
                } else {
                    clonedNeighbors.add(dfs(neighbor, current, visited));
                }
            } else {
                clonedNeighbors.add(visited.get(parent));
            }
        }

        return cloned;
    }
}