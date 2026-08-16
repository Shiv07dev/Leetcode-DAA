class Solution {

    public int[] beautifulArray(int n) {

        int[] ans = new int[n];
        int size = 1;

        ans[0] = 1;

        while (size < n) {

            int newSize = Math.min(size * 2, n);
            int[] next = new int[newSize];

            int index = 0;

            // Generate odd values: 2*x - 1
            for (int i = 0; i < size && index < n; i++) {
                int value = ans[i] * 2 - 1;

                if (value <= n) {
                    next[index++] = value;
                }
            }

            // Generate even values: 2*x
            for (int i = 0; i < size && index < n; i++) {
                int value = ans[i] * 2;

                if (value <= n) {
                    next[index++] = value;
                }
            }

            ans = next;
            size = index;
        }

        return ans;
    }
}