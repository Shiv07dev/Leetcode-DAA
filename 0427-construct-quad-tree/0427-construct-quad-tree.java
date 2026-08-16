class Solution {

    public Node construct(int[][] grid) {
        return build(grid, 0, 0, grid.length);
    }

    private Node build(int[][] grid, int row, int col, int size) {

        // Base case: one cell
        if (size == 1) {
            return new Node(
                grid[row][col] == 1,
                true
            );
        }

        int half = size / 2;

        // Divide into 4 quadrants
        Node topLeft = build(grid, row, col, half);

        Node topRight = build(grid, row, col + half, half);

        Node bottomLeft = build(grid, row + half, col, half);

        Node bottomRight = build(
            grid,
            row + half,
            col + half,
            half
        );

        // If all four children are leaves
        // and have the same value, merge them.
        if (topLeft.isLeaf &&
            topRight.isLeaf &&
            bottomLeft.isLeaf &&
            bottomRight.isLeaf &&
            topLeft.val == topRight.val &&
            topLeft.val == bottomLeft.val &&
            topLeft.val == bottomRight.val) {

            return new Node(topLeft.val, true);
        }

        // Otherwise create an internal node
        return new Node(
            true,
            false,
            topLeft,
            topRight,
            bottomLeft,
            bottomRight
        );
    }
}