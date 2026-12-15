class Solution {
    public int arraySign(int[] nums) {
        long pro = 1;
        for(int n : nums){
            pro *= n;
            if(pro < 0)pro = -1;
            if(pro > 0)pro = 1;
        }

        if(pro == 0)return 0;
        return (pro < 0)?-1:1;
    }
}