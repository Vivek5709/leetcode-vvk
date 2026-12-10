class Solution {
    public int rob(int[] nums) {
        if(nums.length == 1){
            return nums[0];
        }

        int temp1 = nums[0];
        int temp2 = Math.max(nums[0], nums[1]);
        int maxMoney = temp2;

        for(int i = 2; i < nums.length; i++){
            maxMoney = Math.max(
                    temp2,
                    nums[i] + temp1
            );

            temp1 = temp2;
            temp2 = maxMoney;
        }

        return (maxMoney);
    }
}