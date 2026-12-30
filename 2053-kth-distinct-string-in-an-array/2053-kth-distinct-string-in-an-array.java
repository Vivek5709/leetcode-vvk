class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map = new HashMap<>();
        for(String s:arr)map.put(s,map.getOrDefault(s,0)+1);

        String distinct = null;
        int kth = 0;
        for(int i=0;i<arr.length;i++){
            if(map.get(arr[i])==1){
                kth++;
                if(kth==k)distinct=arr[i];
            }
        }
        return((kth<k)?"":distinct);
    }
}