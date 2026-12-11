class Solution {
    public int minimumAverageDifference(int[] nums) {
        int idx = -1;
        long minDiff = Long.MAX_VALUE;

        long []preSum = new long[nums.length];
        preSum[0] = nums[0];
        for(int i = 1; i < nums.length; i++){
            preSum[i] = preSum[i - 1] + nums[i];
        }

        for(int i = 0; i < preSum.length; i++){
            long rightSum = preSum[nums.length - 1] - preSum[i];
            long rightCount = nums.length - 1 - i;

            long avg1 = preSum[i] / (i + 1);
            long avg2 = rightCount == 0?0:rightSum/rightCount;

            long diff = Math.abs(avg1 - avg2);

            if(minDiff > diff){
                minDiff = diff;
                idx = i;
            }
        }

        return idx;   
    }
}