class Solution {
public:
    int maxProfitAssignment(vector<int>& difficulty,
                            vector<int>& profit,
                            vector<int>& worker) {
        
        int n = difficulty.size();

        vector<pair<int,int>> jobs(n);

        for (int i = 0; i < n; ++i)
            jobs[i] = {difficulty[i], profit[i]};

        sort(jobs.begin(), jobs.end());
        sort(worker.begin(), worker.end());

        int ans = 0;
        int best = 0;
        int j = 0;

        for (int ability : worker) {
            while (j < n && jobs[j].first <= ability) {
                best = max(best, jobs[j].second);
                ++j;
            }

            ans += best;
        }

        return ans;
    }
};