class Solution {
public:
    bool primeSubOperation(vector<int>& nums) {
        int mx = *max_element(nums.begin(), nums.end());

        vector<bool> prime(mx + 1, true);
        prime[0] = prime[1] = false;

        for (int i = 2; i * i <= mx; i++) {
            if (prime[i])
                for (int j = i * i; j <= mx; j += i)
                    prime[j] = false;
        }

        int prev = 0;

        for (int x : nums) {
            int p = 0;

            for (int i = x - prev - 1; i >= 2; i--) {
                if (prime[i]) {
                    p = i;
                    break;
                }
            }

            x -= p;

            if (x <= prev)
                return false;

            prev = x;
        }

        return true;
    }
};