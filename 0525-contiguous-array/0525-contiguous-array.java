class Solution {
    public int findMaxLength(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();

        int sum = 0;
        int maxLen = 0;

        // Handle subarrays starting from index 0
        map.put(0, -1);

        for (int i = 0; i < nums.length; i++) {

            // Convert 0 to -1 and 1 to +1
            if (nums[i] == 0) {
                sum--;
            } else {
                sum++;
            }

            // If sum already exists
            if (map.containsKey(sum)) {

                int len = i - map.get(sum);

                maxLen = Math.max(maxLen, len);

            } else {

                // Store only the first occurrence
                map.put(sum, i);
            }
        }

        return maxLen;
    }
}