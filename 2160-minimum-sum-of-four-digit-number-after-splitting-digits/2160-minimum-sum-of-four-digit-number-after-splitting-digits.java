class Solution {
    public int minimumSum(int num) {
        int n[] = new int[4];
        int i = 0;

        while(num > 0){
            n[i] = num % 10;
            i++;
            num /= 10;
        }

        Arrays.sort(n);
        return ((n[0] * 10) +  n[2]) + ((n[1] * 10) +  n[3]);
    }
}