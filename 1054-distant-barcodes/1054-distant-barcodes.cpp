class Solution {
public:
    vector<int> rearrangeBarcodes(vector<int>& barcodes) {
        unordered_map<int, int> freq;

        for (int x : barcodes)
            freq[x]++;

        vector<pair<int, int>> items;

        for (auto& [value, count] : freq)
            items.push_back({count, value});

        sort(items.begin(), items.end(),
             [](const auto& a, const auto& b) {
                 return a.first > b.first;
             });

        int n = barcodes.size();
        vector<int> ans(n);

        int pos = 0;

        for (auto& [count, value] : items) {
            while (count--) {
                if (pos >= n)
                    pos = 1;

                ans[pos] = value;
                pos += 2;
            }
        }

        return ans;
    }
};