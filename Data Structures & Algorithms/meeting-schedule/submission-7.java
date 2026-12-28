/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    class Node {
        Interval interval;
        Node left;
        Node right;
    }

    public boolean canAttendMeetings(List<Interval> intervals) {
        Node root = null;
        Node node;
        for (Interval interval : intervals) {
            node = new Node();
            node.interval = interval;
            if (root != null) {
                if (!insert(root, node)) {
                    return false;
                }
            } else {
                root = node;
            }
        }

        return true;
    }

    private boolean insert(Node root, Node node) {
        Node current = root;

        while (true) {
            if ( (node.interval.start > current.interval.start
                && node.interval.start < current.interval.end) || 
                (node.interval.end > current.interval.start
                && node.interval.end < current.interval.end) ||
                // (node.interval.start == current.interval.start
                // && node.interval.end == current.interval.end) ||
                (node.interval.start <= current.interval.start
                && node.interval.end >= current.interval.end)
                ) {
                return false;
            } else if (node.interval.end <= current.interval.start) {
                if (current.left == null) {
                    current.left = node;
                    return true;
                } else {
                    current = current.left;
                }
            } else if (node.interval.start >= current.interval.end) {
                if (current.right == null) {
                    current.right = node;
                    return true;
                } else {
                    current = current.right;
                }
            }
        }
    }
}
