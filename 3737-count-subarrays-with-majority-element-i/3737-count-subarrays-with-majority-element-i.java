class Solution {
    public int countMajoritySubarrays(int[] nums, int target) {

        int n = nums.length;
        int answer = 0;

        for (int left = 0; left < n; left++) {

            int targetCount = 0;

            for (int right = left; right < n; right++) {

                if (nums[right] == target) {
                    targetCount++;
                }

                // target appears more than half
                if ((targetCount << 1) > (right - left + 1)) {
                    answer++;
                }
            }
        }

        return answer;
    }
}