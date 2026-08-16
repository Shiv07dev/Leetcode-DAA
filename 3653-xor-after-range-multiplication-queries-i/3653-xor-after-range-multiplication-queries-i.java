class Solution {

    public int xorAfterQueries(int[] nums, int[][] queries) {

        final long MOD = 1_000_000_007L;

        for (int[] q : queries) {

            int left = q[0];
            int right = q[1];
            int step = q[2];
            long value = q[3];

            for (int i = left; i <= right; i += step) {
                nums[i] = (int) ((nums[i] * value) % MOD);
            }
        }

        int result = 0;

        for (int num : nums) {
            result ^= num;
        }

        return result;
    }
}