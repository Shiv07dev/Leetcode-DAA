class Solution {

    public void wiggleSort(int[] nums) {

        int n = nums.length;

        // Find median using QuickSelect
        int median = quickSelect(nums, n / 2);

        // 3-way partition with virtual indexing
        int left = 0;
        int mid = 0;
        int right = n - 1;

        while (mid <= right) {

            int index = virtualIndex(mid, n);

            if (nums[index] > median) {

                swap(
                    nums,
                    virtualIndex(left, n),
                    index
                );

                left++;
                mid++;

            } else if (nums[index] < median) {

                swap(
                    nums,
                    index,
                    virtualIndex(right, n)
                );

                right--;

            } else {

                mid++;
            }
        }
    }

    private int virtualIndex(int index, int n) {
        return (2 * index + 1) % (n | 1);
    }

    private int quickSelect(int[] nums, int k) {

        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {

            int pivotIndex = left + ((right - left) >>> 1);
            int pivot = nums[pivotIndex];

            int i = left;
            int j = right;

            while (i <= j) {

                while (nums[i] < pivot) {
                    i++;
                }

                while (nums[j] > pivot) {
                    j--;
                }

                if (i <= j) {
                    swap(nums, i, j);
                    i++;
                    j--;
                }
            }

            if (k <= j) {
                right = j;
            } else if (k >= i) {
                left = i;
            } else {
                return nums[k];
            }
        }

        return nums[k];
    }

    private void swap(int[] nums, int i, int j) {

        if (i != j) {
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
        }
    }
}