class Solution {
    public int minPathSum(int[][] grid) {
        int row0[] = new int[grid[0].length];
        row0[0] = grid[0][0];

        for(int i = 1; i < grid[0].length; i++) row0[i] =  row0[i - 1] + grid[0][i];

        for(int i = 1; i < grid.length; i++){
            row0[0] = row0[0] + grid[i][0];
            for(int j = 1; j < grid[0].length; j++){
                row0[j] = Math.min(grid[i][j] + row0[j - 1],
                                   grid[i][j] + row0[j]);
            }
        }

     return (row0[row0.length - 1]);
    }
}