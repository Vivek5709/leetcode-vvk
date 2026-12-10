class Solution {
    int rob(int []nums, int start, int last){
        if(start == last){
            return nums[start];
        }

        int []temp = new int[last - start + 1];

        temp[0] = nums[start];
        temp[1] = Math.max(nums[start], nums[start + 1]);

        for(int i = 2; i < temp.length; i++){
            temp[i] = Math.max(
                    temp[i - 1],
                    temp[i - 2] + nums[start + i]
            );
        }
         return temp[temp.length - 1];
    }

    public int rob(int[] nums) {
        if(nums.length == 1){
            return nums[0];
        }

        int first = rob(nums, 0, nums.length - 2);
        int second = rob(nums, 1, nums.length - 1);

        return (Math.max(first, second));
    }
}