class Solution {

    public int[] smallestTrimmedNumbers(String[] nums, int[][] queries) {

        int n = nums.length;
        int len = nums[0].length();

        int[] answer = new int[queries.length];

        // order[i] = original index of the i-th smallest number
        // for the current trim.
        int[] order = new int[n];
        int[] temp = new int[n];

        // Initially all numbers are ordered by their original index.
        // This is important for the tie-breaking rule.
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }

        /*
         * Build the ordering incrementally:
         *
         * trim = 1 -> sort by last digit
         * trim = 2 -> sort by second-last digit
         * trim = 3 -> sort by third-last digit
         * ...
         *
         * Stable counting sort guarantees that equal trimmed
         * numbers remain ordered by their original index.
         */
        for (int trim = 1; trim <= len; trim++) {

            int digitPosition = len - trim;

            // Counting sort by current digit.
            int[] count = new int[10];

            for (int i = 0; i < n; i++) {
                int index = order[i];
                int digit = nums[index].charAt(digitPosition) - '0';
                count[digit]++;
            }

            // Prefix sums
            for (int d = 1; d < 10; d++) {
                count[d] += count[d - 1];
            }

            // Stable placement
            for (int i = n - 1; i >= 0; i--) {
                int index = order[i];
                int digit = nums[index].charAt(digitPosition) - '0';

                temp[--count[digit]] = index;
            }

            // Swap arrays
            int[] swap = order;
            order = temp;
            temp = swap;

            // Answer queries having this trim.
            for (int q = 0; q < queries.length; q++) {

                if (queries[q][1] == trim) {
                    answer[q] = order[queries[q][0] - 1];
                }
            }
        }

        return answer;
    }
}