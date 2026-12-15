class Solution {
    public int[][] findFarmland(int[][] land) {
        List<int[]> list = new ArrayList<>();

        for(int i = 0; i < land.length; i++){
            for(int j = 0; j < land[0].length; j++){
                if(land[i][j] == 1){
                    int i_ = i;
                    int j_ = j;

                    while( j_+1 < land[0].length && land[i][j_ + 1] == 1){
                        j_++;
                    }

                    while(i_+1 < land.length && land[i_+1][j] == 1){
                        i_++;
                    }

                    list.add(new int[]{i,j,i_,j_});

                    for(int r = i; r <= i_; r++){
                        for(int c = j; c <= j_; c++){
                            land[r][c] = 0;
                        }
                    }
                }
            }
        }

        int ans[][] = new int[list.size()][4];
        for(int i = 0; i < list.size(); i++){
            ans[i] = list.get(i);
        }
        
        return ans;
    }
}