class Solution {
public:
    int findMinimumTime(vector<vector<int>>& tasks) {
        sort(tasks.begin(), tasks.end(),
             [](const vector<int>& a, const vector<int>& b) {
                 return a[1] < b[1];
             });

        vector<bool> used(2001, false);
        int ans = 0;

        for (auto& task : tasks) {
            int start = task[0];
            int end = task[1];
            int duration = task[2];

            // Count already active time
            for (int t = start; t <= end; t++) {
                if (used[t])
                    duration--;
            }

            // Add new active times from the latest possible positions
            for (int t = end; t >= start && duration > 0; t--) {
                if (!used[t]) {
                    used[t] = true;
                    ans++;
                    duration--;
                }
            }
        }

        return ans;
    }
};