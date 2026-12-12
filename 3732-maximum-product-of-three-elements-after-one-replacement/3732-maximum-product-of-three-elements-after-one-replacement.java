class Solution {
    public long maxProduct(int[] nums) {
        long max1 = Long.MIN_VALUE;
        long max2 = Long.MIN_VALUE;

        for(int i : nums){
            long n = Math.abs(i);

            if(n >= max1){
                max2 = max1;
                max1 = n;
            }else if(n <= max1 && n > max2){
                max2 = n;
            }
        }

        return (max1 * max2 * 100000);
    }
}