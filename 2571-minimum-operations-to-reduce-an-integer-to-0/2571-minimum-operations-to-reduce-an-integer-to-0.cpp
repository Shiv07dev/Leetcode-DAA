class Solution {
public:
    int minOperations(int n) {
        int ans = 0;

        while (n) {
            if (!(n & 1)) {
                n >>= 1;
            } else {
                ++ans;

                if (n == 1) break;

                if (n & 2)
                    ++n;
                else
                    --n;
            }
        }

        return ans;
    }
};