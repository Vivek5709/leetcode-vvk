class Solution {
    public int longestSubarray(int[] nums) {
        int []left = new int[nums.length];
        int []right = new int[nums.length];
        int maxLen = 0;

        left[0] = 1;
        right[nums.length - 1] = 1;

        for(int i = 1; i < nums.length; i++){
            if(nums[i] >= nums[i - 1]) left[i] = left[i - 1] + 1;
            else left[i] = 1;
        }
        for(int i = nums.length - 2; i >= 0; i--){
            if(nums[i] <= nums[i + 1])right[i] = right[i + 1] + 1;
            else right[i] = 1;
        }

       int ans = 1;
        for(int i = 0; i < nums.length; i++){
            int l = (i > 0)?left[i - 1]:0;
            int r = (i < nums.length - 1)?right[i + 1]:0;

            if(i > 0 && i < nums.length - 1 && nums[i - 1] > nums[i + 1]){
                ans = Math.max(ans, Math.max(l + 1, r + 1));
            }else{
                ans = Math.max(ans, l + r + 1);
            }
        }

        return (ans);
    }
}