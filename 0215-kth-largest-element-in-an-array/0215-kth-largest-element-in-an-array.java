class Solution {

    public int findKthLargest(int[] nums, int k) {

        int target = nums.length - k;

        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {

            // Median-of-three pivot
            int mid = left + ((right - left) >>> 1);

            int a = nums[left];
            int b = nums[mid];
            int c = nums[right];

            int pivot;

            if ((a <= b && b <= c) || (c <= b && b <= a)) {
                pivot = b;
            } else if ((b <= a && a <= c) || (c <= a && a <= b)) {
                pivot = a;
            } else {
                pivot = c;
            }

            /*
             * 3-way partition:
             *
             * [left ... less-1]     < pivot
             * [less ... greater]   == pivot
             * [greater+1 ... right] > pivot
             */
            int less = left;
            int current = left;
            int greater = right;

            while (current <= greater) {

                if (nums[current] < pivot) {

                    swap(nums, less, current);
                    less++;
                    current++;

                } else if (nums[current] > pivot) {

                    swap(nums, current, greater);
                    greater--;

                } else {

                    current++;
                }
            }

            // Target is inside the equal section
            if (target >= less && target <= greater) {
                return nums[target];
            }

            // Search left part
            if (target < less) {
                right = less - 1;
            }

            // Search right part
            else {
                left = greater + 1;
            }
        }

        return -1;
    }

    private void swap(int[] nums, int i, int j) {

        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}