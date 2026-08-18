class Solution {
public:
    int maxSumDistinctTriplet(vector<int>& x, vector<int>& y) {
        int n = x.size();

        vector<pair<int, int>> a(n);

        for (int i = 0; i < n; ++i)
            a[i] = {y[i], x[i]};

        sort(a.rbegin(), a.rend());

        int ans = 0;
        int cnt = 0;
        int x1 = -1, x2 = -1, x3 = -1;

        for (auto& [val, key] : a) {
            if (key == x1 || key == x2 || key == x3)
                continue;

            ans += val;

            if (cnt == 0) x1 = key;
            else if (cnt == 1) x2 = key;
            else x3 = key;

            if (++cnt == 3)
                return ans;
        }

        return -1;
    }
};