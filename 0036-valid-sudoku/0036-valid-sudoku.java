class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(int i = 0;i<9;i++){
            for(int j= 0;j<9;j++){
                if(board[i][j] == '.'){
                    continue;
                }
                if(!isval(board,i,j,board[i][j])){
                    return false;
                }
            }
        }
        return true;
    }
    public boolean isval(char[][] board,int row ,int col,char num){
        for(int i =0;i<9;i++){
            if(i!= col && board[row][i] == num){
                return false;
            }
            if(i!= row && board[i][col] == num){
                return false;
            }
            int nr = 3*(row/3) +i /3;
            int nc = 3 * (col/3) + i%3;
            if( (nr != row || nc != col) && board[nr][nc] == num){
                return false;
            }
        }
        return true;
    }


}