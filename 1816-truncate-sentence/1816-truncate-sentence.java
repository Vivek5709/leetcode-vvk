class Solution {
    public String truncateSentence(String s, int k) {
        int i = 0;
        int counter = 0;

        for(i = 0; i < s.length(); i++){
            if(s.charAt(i) == ' ') counter++;
            if(counter == k) break;
        }

        return (s.substring(0,i));
    }
}