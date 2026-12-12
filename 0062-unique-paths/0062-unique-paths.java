class Solution {
    public int uniquePaths(int m, int n) {
        int []cols = new int[m - 1];
        int []rows = new int[n - 1];

        Arrays.fill(cols, 1);
        Arrays.fill(rows, 1);

        for(int i = 0; i < rows.length; i++){
            for(int j = 0; j < cols.length; j++){
                cols[j] = rows[i] + cols[j];
                rows[i] = cols[j];
            }
        }
        
        if(cols.length == 0 && rows.length == 0) return 1;

        return (cols.length != 0)?cols[cols.length-1]:rows[rows.length - 1];
    }
}