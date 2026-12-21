class Solution {
    public String reversePrefix(String word, char ch) {
        int i = 0;
        for(i = 0; i < word.length(); i++) if(word.charAt(i) == ch) break;

        if(i == word.length()) return word;
        
        String s = word.substring(0, i + 1);
        StringBuilder sb = new StringBuilder(s);

        sb = sb.reverse();
        s = sb.toString() + word.substring(i + 1, word.length());

        return s;
    }
}