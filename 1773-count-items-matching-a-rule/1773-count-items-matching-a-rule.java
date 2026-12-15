class Solution {
    public int countMatches(List<List<String>> items, String ruleKey, String ruleValue) {
        int check = 0;
        if(ruleKey.equals("color")) check = 1;
        else if(ruleKey.equals("name")) check = 2;

        int count = 0;
        for(int i = 0; i < items.size(); i++){
            if(items.get(i).get(check).equals(ruleValue)) count++;
        }

        return count;
    }
}