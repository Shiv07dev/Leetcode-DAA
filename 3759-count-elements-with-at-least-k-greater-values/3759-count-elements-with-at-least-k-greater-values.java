class Solution {

    public int countElements(int[] nums, int k) {

        int n = nums.length;

        if (k == 0) {
            return n;
        }

        // Index of the kth largest element
        // in ascending order.
        int target = n - k;

        int threshold = quickSelect(nums, target);

        int answer = 0;

        // An element qualifies iff there are at least
        // k elements strictly greater than it.
        for (int num : nums) {
            if (num < threshold) {
                answer++;
            }
        }

        return answer;
    }

    private int quickSelect(int[] nums, int target) {

        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {

            int pivot = nums[left + ((right - left) >>> 1)];

            // 3-way partition:
            // [left ... low-1]      < pivot
            // [low ... high]       == pivot
            // [high+1 ... right]   > pivot

            int low = left;
            int current = left;
            int high = right;

            while (current <= high) {

                if (nums[current] < pivot) {
                    swap(nums, low++, current++);
                }
                else if (nums[current] > pivot) {
                    swap(nums, current, high--);
                }
                else {
                    current++;
                }
            }

            // Target is inside the equal section.
            if (target >= low && target <= high) {
                return nums[target];
            }

            if (target < low) {
                right = low - 1;
            }
            else {
                left = high + 1;
            }
        }

        return nums[target];
    }

    private void swap(int[] nums, int i, int j) {

        if (i != j) {
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
        }
    }
}