class Solution {
public:
    struct Node {
        long long score = 0;
        array<int, 4> ids{};
        int cnt = 0;
    };

    // Returns true if a is lexicographically smaller than b
    bool lexSmaller(const Node& a, const Node& b) {
        int m = min(a.cnt, b.cnt);

        for (int i = 0; i < m; ++i) {
            if (a.ids[i] != b.ids[i])
                return a.ids[i] < b.ids[i];
        }

        return a.cnt < b.cnt;
    }

    bool better(const Node& a, const Node& b) {
        if (a.score != b.score)
            return a.score > b.score;

        return lexSmaller(a, b);
    }

    vector<int> maximumWeight(vector<vector<int>>& intervals) {
        int n = intervals.size();

        // {start, end, weight, original index}
        vector<array<int, 4>> a(n);

        for (int i = 0; i < n; ++i) {
            a[i] = {
                intervals[i][0],
                intervals[i][1],
                intervals[i][2],
                i
            };
        }

        // Sort by start
        sort(a.begin(), a.end());

        // Starts for binary search
        vector<int> starts(n);

        for (int i = 0; i < n; ++i)
            starts[i] = a[i][0];

        /*
            dp[k][i]

            Best answer using intervals [i ... n-1]
            with at most k intervals.
        */

        vector<array<Node, 5>> dp(n + 1);

        // dp[n][*] is already {0, empty}

        for (int i = n - 1; i >= 0; --i) {

            // Skip interval i
            for (int k = 1; k <= 4; ++k)
                dp[i][k] = dp[i + 1][k];

            // Find first interval with start > current end
            int next =
                upper_bound(
                    starts.begin() + i + 1,
                    starts.end(),
                    a[i][1]
                ) - starts.begin();

            for (int k = 1; k <= 4; ++k) {

                Node take = dp[next][k - 1];

                // Add current interval
                take.score += a[i][2];

                // Insert original index while keeping sorted order
                int pos = 0;

                while (pos < take.cnt &&
                       take.ids[pos] < a[i][3]) {
                    ++pos;
                }

                for (int j = take.cnt; j > pos; --j)
                    take.ids[j] = take.ids[j - 1];

                take.ids[pos] = a[i][3];
                ++take.cnt;

                if (better(take, dp[i][k]))
                    dp[i][k] = take;
            }
        }

        vector<int> ans;

        for (int i = 0; i < dp[0][4].cnt; ++i)
            ans.push_back(dp[0][4].ids[i]);

        return ans;
    }
};