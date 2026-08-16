class Solution {

    public String kthLargestNumber(String[] nums, int k) {

        int target = nums.length - k;

        quickSelect(nums, 0, nums.length - 1, target);

        return nums[target];
    }

    private void quickSelect(String[] nums, int left, int right, int target) {

        while (left < right) {

            int mid = left + ((right - left) >>> 1);

            // Median-of-three pivot selection
            if (greater(nums[left], nums[mid])) {
                swap(nums, left, mid);
            }

            if (greater(nums[mid], nums[right])) {
                swap(nums, mid, right);
            }

            if (greater(nums[left], nums[mid])) {
                swap(nums, left, mid);
            }

            String pivot = nums[mid];

            // 3-way partition
            int low = left;
            int i = left;
            int high = right;

            while (i <= high) {

                int cmp = compare(nums[i], pivot);

                if (cmp < 0) {
                    swap(nums, low++, i++);
                }
                else if (cmp > 0) {
                    swap(nums, i, high--);
                }
                else {
                    i++;
                }
            }

            if (target < low) {
                right = low - 1;
            }
            else if (target > high) {
                left = high + 1;
            }
            else {
                return;
            }
        }
    }

    /*
     * Returns:
     * < 0 → a < b
     *   0 → a == b
     * > 0 → a > b
     */
    private int compare(String a, String b) {

        if (a.length() != b.length()) {
            return Integer.compare(a.length(), b.length());
        }

        return a.compareTo(b);
    }

    private boolean greater(String a, String b) {
        return compare(a, b) > 0;
    }

    private void swap(String[] nums, int i, int j) {

        if (i != j) {
            String temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
        }
    }
}