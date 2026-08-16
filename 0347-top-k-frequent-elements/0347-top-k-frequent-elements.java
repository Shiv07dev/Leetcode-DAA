class Solution {

    public int[] topKFrequent(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int x : nums) {
            map.put(x, map.getOrDefault(x, 0) + 1);
        }

        // Convert map entries to arrays
        int size = map.size();

        int[] values = new int[size];
        int[] counts = new int[size];

        int index = 0;

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            values[index] = entry.getKey();
            counts[index] = entry.getValue();
            index++;
        }

        // Bucket linked lists using arrays
        int[] head = new int[nums.length + 1];
        int[] next = new int[size];

        java.util.Arrays.fill(head, -1);

        for (int i = 0; i < size; i++) {
            int count = counts[i];

            next[i] = head[count];
            head[count] = i;
        }

        int[] result = new int[k];
        index = 0;

        for (int count = nums.length; count > 0 && index < k; count--) {

            for (int i = head[count]; i != -1 && index < k; i = next[i]) {
                result[index++] = values[i];
            }
        }

        return result;
    }
}