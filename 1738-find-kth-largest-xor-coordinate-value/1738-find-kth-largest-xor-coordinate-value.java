class Solution {

    public int kthLargestValue(int[][] matrix, int k) {

        int m = matrix.length;
        int n = matrix[0].length;

        // Every value < 2^20, so every XOR is also < 2^20.
        int[] freq = new int[1 << 20];

        // 1D prefix-XOR array.
        int[] dp = new int[n];

        for (int i = 0; i < m; i++) {

            int left = 0;
            int diagonal = 0;

            for (int j = 0; j < n; j++) {

                int top = dp[j];

                int value = matrix[i][j]
                          ^ top
                          ^ left
                          ^ diagonal;

                dp[j] = value;
                left = value;
                diagonal = top;

                freq[value]++;
            }
        }

        // Find kth largest.
        for (int value = freq.length - 1; value >= 0; value--) {

            k -= freq[value];

            if (k <= 0) {
                return value;
            }
        }

        return 0;
    }
}