class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int max = candies[0];
        for(int cnady : candies) max = Math.max(max, cnady);

        List<Boolean> ans = new ArrayList<>();
        for(int i = 0; i < candies.length; i++){
            if(candies[i] + extraCandies >= max)ans.add(true);
            else ans.add(false);
        }

        return ans;
    }
}