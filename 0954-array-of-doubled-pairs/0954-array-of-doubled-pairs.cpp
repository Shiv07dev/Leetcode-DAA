class Solution {
public:
    bool canReorderDoubled(vector<int>& arr) {
        unordered_map<int, int> freq;

        for (int x : arr)
            freq[x]++;

        vector<int> keys;
        keys.reserve(freq.size());

        for (auto& [x, count] : freq)
            keys.push_back(x);

        sort(keys.begin(), keys.end(),
             [](int a, int b) {
                 return abs(a) < abs(b);
             });

        for (int x : keys) {
            if (freq[x] == 0)
                continue;

            int need = 2 * x;

            if (freq[need] < freq[x])
                return false;

            freq[need] -= freq[x];
            freq[x] = 0;
        }

        return true;
    }
};