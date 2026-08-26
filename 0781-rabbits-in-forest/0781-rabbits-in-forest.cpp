class Solution {
public:
    int numRabbits(vector<int>& answers) {

        unordered_map<int, int> freq;

        // Count how many rabbits gave each answer
        for (int x : answers) {
            freq[x]++;
        }

        int result = 0;

        for (auto &[x, count] : freq) {

            // Total rabbits required in one color group
            int groupSize = x + 1;

            // Number of groups required
            int groups = (count + groupSize - 1) / groupSize;

            result += groups * groupSize;
        }

        return result;
    }
};