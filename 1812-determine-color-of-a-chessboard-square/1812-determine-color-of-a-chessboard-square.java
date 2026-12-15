class Solution {
    public boolean squareIsWhite(String coordinates) {
        int col = coordinates.charAt(0) - 0 - 96;
        int row = Integer.parseInt(coordinates.substring(1,2));

        if(col %2 != 0 && row%2 != 0) return(false);
        else if(col %2 == 0 && row%2 == 0) return(false);
        else if(row%2 != 0 && col%2==0) return(true);
        else return(true);
    }
}