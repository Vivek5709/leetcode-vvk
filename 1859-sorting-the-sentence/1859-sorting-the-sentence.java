class Solution {
    public String sortSentence(String s) {
        String []words = s.split(" ");
        String []ans = new String[words.length];
        String nums = "123456789";

        for(int i = 0; i < words.length; i++){
            int idx = 0;
            for(int j = 0; j < words[i].length(); j++){
                String sub = words[i].substring(j, j+1);
                if(nums.contains(sub)){
                   idx = Integer.parseInt(sub) - 1;
                   ans[idx] = words[i].replace(sub, "");
               }
            }
        }

        return (String.join(" ", ans));
    }
}