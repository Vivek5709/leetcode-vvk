class Solution {
    public String reverseVowels(String s) {
        char []ch = s.toCharArray();
        int left = 0;
        int right = ch.length - 1;
        String vowel = "aeiouAEIOU";

        while(left <= right){
            if(vowel.indexOf(ch[left]) != -1 && vowel.indexOf(ch[right]) != -1){
                char temp = ch[left];
                ch[left] = ch[right];
                ch[right] = temp;
                left++;
                right--;
            }
            else if(vowel.indexOf(ch[left]) != -1 && vowel.indexOf(ch[right]) == -1) right--;
            else if(vowel.indexOf(ch[left]) == -1 && vowel.indexOf(ch[right]) != -1) left++;
            else{
                left++;
                right--;
            }
        }

        return (new String(ch));
    }
}