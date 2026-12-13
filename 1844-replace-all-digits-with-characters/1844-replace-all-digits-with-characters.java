class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder(s);
        for(int i = 1; i <sb.length(); i+=2){
            int n = sb.charAt(i) - '0';
            //System.out.println(n);
            int c = sb.charAt(i - 1) + n;
            sb.setCharAt(i, (char)(c));
        }
        
        return sb.toString();
    }
}