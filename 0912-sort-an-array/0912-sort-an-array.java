class Solution {

    public int[] sortArray(int[] nums) {

        // nums[i] is in [-50000, 50000]
        int[] count = new int[100001];

        // Count frequencies
        for (int num : nums) {
            count[num + 50000]++;
        }

        // Rebuild the array directly
        int index = 0;

        for (int i = 0; i < count.length; i++) {

            int frequency = count[i];

            while (frequency-- > 0) {
                nums[index++] = i - 50000;
            }
        }

        return nums;
    }
}