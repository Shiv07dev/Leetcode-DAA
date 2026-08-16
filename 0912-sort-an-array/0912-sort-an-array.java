class Solution {

    public int[] sortArray(int[] nums) {

        quickSort(nums, 0, nums.length - 1);

        return nums;
    }

    private void quickSort(int[] nums, int left, int right) {

        while (left < right) {

            // Median-of-three pivot
            int mid = left + ((right - left) >>> 1);

            if (nums[mid] < nums[left]) {
                swap(nums, left, mid);
            }

            if (nums[right] < nums[left]) {
                swap(nums, left, right);
            }

            if (nums[right] < nums[mid]) {
                swap(nums, mid, right);
            }

            int pivot = nums[mid];

            // 3-way partition
            int low = left;
            int i = left;
            int high = right;

            while (i <= high) {

                if (nums[i] < pivot) {

                    swap(nums, low++, i++);

                } else if (nums[i] > pivot) {

                    swap(nums, i, high--);

                } else {

                    i++;
                }
            }

            /*
             * Recurse into the smaller partition.
             * Process the larger one iteratively.
             *
             * This keeps stack space at O(log n)
             * even for unfavorable partitions.
             */
            if (low - left < right - high) {

                quickSort(nums, left, low - 1);
                left = high + 1;

            } else {

                quickSort(nums, high + 1, right);
                right = low - 1;
            }
        }
    }

    private void swap(int[] nums, int i, int j) {

        if (i != j) {
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
        }
    }
}