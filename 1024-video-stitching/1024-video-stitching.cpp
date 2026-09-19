class Solution {
public:
    int videoStitching(vector<vector<int>>& clips, int time) {
        sort(clips.begin(), clips.end());

        int n = clips.size();
        int i = 0;
        int currentEnd = 0;
        int farthest = 0;
        int count = 0;

        while (currentEnd < time) {
            while (i < n && clips[i][0] <= currentEnd) {
                farthest = max(farthest, clips[i][1]);
                i++;
            }

            if (farthest == currentEnd)
                return -1;

            currentEnd = farthest;
            count++;
        }

        return count;
    }
};