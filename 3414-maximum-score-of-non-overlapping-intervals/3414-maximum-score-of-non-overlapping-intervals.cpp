class Solution {
public:
    struct State {
        long long score;
        vector<int> ids;
    };

    vector<array<long long, 4>> a;
    vector<vector<State>> memo;
    vector<long long> starts;

    bool better(const State& x, const State& y) {
        if (x.score != y.score)
            return x.score > y.score;
        return x.ids < y.ids;
    }

    State solve(int i, int k) {
        if (i >= a.size() || k == 0)
            return {0, {}};

        if (memo[i][k].score != -1)
            return memo[i][k];

        // Option 1: Skip current interval
        State skip = solve(i + 1, k);

        // Option 2: Take current interval
        long long right = a[i][1];
        long long weight = a[i][2];
        int originalIndex = (int)a[i][3];

        // First interval whose start > current right
        int next = upper_bound(starts.begin(), starts.end(), right)
                   - starts.begin();

        State nxt = solve(next, k - 1);

        State take;
        take.score = weight + nxt.score;
        take.ids = nxt.ids;
        take.ids.push_back(originalIndex);

        sort(take.ids.begin(), take.ids.end());

        if (better(take, skip))
            return memo[i][k] = take;

        return memo[i][k] = skip;
    }

    vector<int> maximumWeight(vector<vector<int>>& intervals) {
        int n = intervals.size();

        a.resize(n);

        for (int i = 0; i < n; i++) {
            a[i] = {
                intervals[i][0],
                intervals[i][1],
                intervals[i][2],
                i
            };
        }

        // Sort by starting point
        sort(a.begin(), a.end());

        starts.resize(n);

        for (int i = 0; i < n; i++)
            starts[i] = a[i][0];

        memo.assign(n, vector<State>(5, {-1, {}}));

        return solve(0, 4).ids;
    }
};