class Solution {
public:
    int maxSumDistinctTriplet(vector<int>& x, vector<int>& y) {
        unordered_map<int, int> mp;

        for (int i = 0; i < x.size(); ++i)
            mp[x[i]] = max(mp[x[i]], y[i]);

        int a = -1, b = -1, c = -1;

        for (auto& [key, val] : mp) {
            if (val > a) {
                c = b;
                b = a;
                a = val;
            }
            else if (val > b) {
                c = b;
                b = val;
            }
            else if (val > c) {
                c = val;
            }
        }

        return c == -1 ? -1 : a + b + c;
    }
};