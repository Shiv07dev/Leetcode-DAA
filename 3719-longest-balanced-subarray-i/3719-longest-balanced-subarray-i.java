class Solution {

    public int longestBalanced(int[] nums) {

        int n = nums.length;
        int answer = 0;

        // nums[i] <= 100000
        int[] seen = new int[100001];
        int stamp = 0;

        for (int left = 0; left < n; left++) {

            // If even taking everything remaining cannot beat answer
            if (n - left <= answer) {
                break;
            }

            stamp++;

            int even = 0;
            int odd = 0;

            for (int right = left; right < n; right++) {

                int x = nums[right];

                // First occurrence in this subarray
                if (seen[x] != stamp) {

                    seen[x] = stamp;

                    if ((x & 1) == 0) {
                        even++;
                    } else {
                        odd++;
                    }
                }

                if (even == odd) {
                    answer = Math.max(answer, right - left + 1);
                }
            }
        }

        return answer;
    }
}