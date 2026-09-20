class Solution {
public:
    int movesToMakeZigzag(vector<int>& nums) {
        int even = 0;
        int odd = 0;
        int n = nums.size();

        for (int i = 0; i < n; ++i) {
            int left  = (i == 0) ? 1001 : nums[i - 1];
            int right = (i == n - 1) ? 1001 : nums[i + 1];

            int dec = nums[i] - min(left, right) + 1;

            if (dec > 0) {
                if (i & 1)
                    odd += dec;
                else
                    even += dec;
            }
        }

        return min(even, odd);
    }
};