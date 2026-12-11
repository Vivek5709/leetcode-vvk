class Solution {
    public boolean canJump(int[] nums) {
        int maxReach = 0;
        for(int i = 0; i < nums.length; i++){
            if(i > maxReach){
                //System.out.println(false);
                return false;
            }
            maxReach = Math.max(maxReach, nums[i] + i);

            if(maxReach >= nums.length - 1){
                //System.out.println(true);
                return true;
            }
        }

        return(true);
    }
}