class Solution {
public:
    int maxSumDivThree(vector<int>& nums) {
        const int NEG = -1e9;

        vector<int> dp = {0, NEG, NEG};

        for (int x : nums) {
            vector<int> next = dp;

            for (int r = 0; r < 3; r++) {
                if (dp[r] == NEG)
                    continue;

                int newR = (r + x) % 3;

                next[newR] = max(
                    next[newR],
                    dp[r] + x
                );
            }

            dp = next;
        }

        return dp[0];
    }
};