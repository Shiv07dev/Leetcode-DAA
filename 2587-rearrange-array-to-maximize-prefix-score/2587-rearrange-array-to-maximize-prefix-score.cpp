class Solution {
public:
    int maxScore(vector<int>& nums) {
        sort(nums.rbegin(), nums.rend());

        long long sum = 0;
        int ans = 0;

        for (int x : nums) {
            sum += x;

            if (sum <= 0)
                break;

            ans++;
        }

        return ans;
    }
};