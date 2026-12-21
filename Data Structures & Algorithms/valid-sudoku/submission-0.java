class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashSet<String> set = new HashSet<>();
        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                char value = board[i][j];
                if(value == '.') continue;
                int box = (i/3) * 3 + (j/3);
                if(!set.add(value + "in row " + i) ||
                   !set.add(value + "in col " + j) ||
                   !set.add(value + "in box " + box))
                   return false;
            }
        }
        return true;
    }
}
