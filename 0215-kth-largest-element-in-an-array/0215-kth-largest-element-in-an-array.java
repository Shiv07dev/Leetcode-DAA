class Solution {

    public int findKthLargest(int[] nums, int k) {

        int target = nums.length - k;

        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {

            int pivotIndex = partition(nums, left, right);

            if (pivotIndex == target) {
                return nums[pivotIndex];
            }

            if (pivotIndex < target) {
                left = pivotIndex + 1;
            } else {
                right = pivotIndex - 1;
            }
        }

        return -1;
    }

    private int partition(int[] nums, int left, int right) {

        // Middle element as pivot
        int mid = left + (right - left) / 2;

        // Move pivot to the end
        swap(nums, mid, right);

        int pivot = nums[right];
        int index = left;

        // Elements smaller than pivot go to the left
        for (int i = left; i < right; i++) {

            if (nums[i] < pivot) {
                swap(nums, i, index);
                index++;
            }
        }

        // Put pivot in its correct position
        swap(nums, index, right);

        return index;
    }

    private void swap(int[] nums, int i, int j) {

        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}