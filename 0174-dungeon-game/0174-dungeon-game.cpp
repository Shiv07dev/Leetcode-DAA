class Solution {
public:
    int calculateMinimumHP(vector<vector<int>>& dungeon) {
        int m = dungeon.size();
        int n = dungeon[0].size();

        const int INF = 1e9;

        vector<int> dp(n + 1, INF);

        dp[n - 1] = 1;

        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {

                int need = min(dp[j], dp[j + 1]) - dungeon[i][j];

                dp[j] = max(1, need);
            }
        }

        return dp[0];
    }
};