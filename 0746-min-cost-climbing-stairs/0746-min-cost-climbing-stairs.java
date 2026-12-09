class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int temp1 = 0;
        int temp2 = 0;
        int minCost = 0;

        for(int i = 2; i<=cost.length; i++){
            minCost = Math.min(
                    temp1 + cost[i - 2],
                    temp2 + cost[i - 1]
            );

            temp1 = temp2;
            temp2 = minCost;
        }

        return minCost;
    }
}