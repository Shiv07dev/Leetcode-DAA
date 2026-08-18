class Solution {
public:
    int leastInterval(vector<char>& tasks, int n) {
        int freq[26] = {};

        for (char c : tasks)
            ++freq[c - 'A'];

        int mx = 0;
        int count = 0;

        for (int f : freq) {
            if (f > mx) {
                mx = f;
                count = 1;
            }
            else if (f == mx) {
                ++count;
            }
        }

        return max((int)tasks.size(), (mx - 1) * (n + 1) + count);
    }
};