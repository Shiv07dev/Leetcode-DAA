class Solution {

    public Node construct(int[][] grid) {
        return build(grid, 0, 0, grid.length);
    }

    private Node build(int[][] g, int r, int c, int n) {

        if (n == 1) {
            return new Node(g[r][c] == 1, true);
        }

        int h = n >> 1;

        Node a = build(g, r, c, h);
        Node b = build(g, r, c + h, h);
        Node d = build(g, r + h, c, h);
        Node e = build(g, r + h, c + h, h);

        if (a.isLeaf && b.isLeaf && d.isLeaf && e.isLeaf &&
            a.val == b.val && a.val == d.val && a.val == e.val) {
            return a;
        }

        return new Node(true, false, a, b, d, e);
    }
}