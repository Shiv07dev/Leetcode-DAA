class Solution {

    public int[][] kClosest(int[][] points, int k) {

        int left = 0;
        int right = points.length - 1;

        while (left <= right) {

            int pivotIndex = left + ((right - left) >>> 1);
            int pivotDist = distance(points[pivotIndex]);

            // 3-way partition
            int low = left;
            int i = left;
            int high = right;

            while (i <= high) {

                int dist = distance(points[i]);

                if (dist < pivotDist) {
                    swap(points, low++, i++);
                } 
                else if (dist > pivotDist) {
                    swap(points, i, high--);
                } 
                else {
                    i++;
                }
            }

            // First k elements are enough
            if (k - 1 < low) {
                right = low - 1;
            } 
            else if (k - 1 > high) {
                left = high + 1;
            } 
            else {
                break;
            }
        }

        int[][] result = new int[k][];
        System.arraycopy(points, 0, result, 0, k);

        return result;
    }

    private int distance(int[] point) {
        return point[0] * point[0] + point[1] * point[1];
    }

    private void swap(int[][] points, int i, int j) {

        if (i != j) {
            int[] temp = points[i];
            points[i] = points[j];
            points[j] = temp;
        }
    }
}