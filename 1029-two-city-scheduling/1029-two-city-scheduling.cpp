class Solution {
public:
    int twoCitySchedCost(vector<vector<int>>& costs) {
        sort(costs.begin(), costs.end(),
             [](const auto& a, const auto& b) {
                 return a[0] - a[1] < b[0] - b[1];
             });

        int n = costs.size() / 2;
        int ans = 0;

        for (int i = 0; i < 2 * n; ++i) {
            ans += (i < n) ? costs[i][0] : costs[i][1];
        }

        return ans;
    }
};