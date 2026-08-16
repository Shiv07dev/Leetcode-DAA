class Solution {

    private int[][] grid;
    private int value;

    public int[][] specialGrid(int n) {

        int size = 1 << n;

        grid = new int[size][size];
        value = 0;

        fill(0, size, 0, size);

        return grid;
    }

    private void fill(int r1, int r2, int c1, int c2) {

        if (r2 - r1 == 1) {
            grid[r1][c1] = value++;
            return;
        }

        int rm = (r1 + r2) >>> 1;
        int cm = (c1 + c2) >>> 1;

        // Top-right
        fill(r1, rm, cm, c2);

        // Bottom-right
        fill(rm, r2, cm, c2);

        // Bottom-left
        fill(rm, r2, c1, cm);

        // Top-left
        fill(r1, rm, c1, cm);
    }
}