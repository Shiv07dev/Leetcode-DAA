class Solution {

    public int longestSubstring(String s, int k) {

        if (s.length() < k) {
            return 0;
        }

        return solve(s, k, 0, s.length() - 1);
    }

    private int solve(String s, int k, int left, int right) {

        if (right - left + 1 < k) {
            return 0;
        }

        int[] freq = new int[26];

        // Count characters in current range
        for (int i = left; i <= right; i++) {
            freq[s.charAt(i) - 'a']++;
        }

        // Find a character that cannot belong
        // to any valid substring in this range.
        for (int i = left; i <= right; i++) {

            if (freq[s.charAt(i) - 'a'] < k) {

                int split = i;

                // Skip consecutive invalid characters
                while (split <= right &&
                       freq[s.charAt(split) - 'a'] < k) {
                    split++;
                }

                int leftPart = solve(s, k, left, i - 1);
                int rightPart = solve(s, k, split, right);

                return Math.max(leftPart, rightPart);
            }
        }

        // Every character occurs at least k times
        return right - left + 1;
    }
}