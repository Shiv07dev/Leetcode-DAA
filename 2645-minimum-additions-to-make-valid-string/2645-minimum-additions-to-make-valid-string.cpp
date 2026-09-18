class Solution {
public:
    int addMinimum(string word) {
        int ans = 0;
        int i = 0;

        while (i < word.size()) {
            // Every valid group must be "abc"
            
            // 'a'
            if (word[i] == 'a') {
                i++;
            } else {
                ans++;
            }

            // 'b'
            if (i < word.size() && word[i] == 'b') {
                i++;
            } else {
                ans++;
            }

            // 'c'
            if (i < word.size() && word[i] == 'c') {
                i++;
            } else {
                ans++;
            }
        }

        return ans;
    }
};