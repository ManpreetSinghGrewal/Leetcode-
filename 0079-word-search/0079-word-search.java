class Solution {
    public boolean dfs(char[][]board, String word,int i, int j,int idx){
        if(idx == word.length()){
            return true;
        }
        if(i<0 || j<0 || i>=board.length || j>=board[0].length || word.charAt(idx) != board[i][j]){
            return false;
        }
        char temp = board[i][j];
        board[i][j] = '#';
        boolean found = dfs(board,word,i+1,j,idx+1)||
        dfs(board,word,i-1,j,idx+1)||
        dfs(board,word,i,j-1,idx+1)||
        dfs(board,word,i,j+1,idx+1);
        board[i][j] = temp;

        return found;
    }
    public boolean exist(char[][] board, String word) {
        int m = board.length;
        int n= board[0].length;

        if(word.length() > m*n)return false;

        for(int i = 0;i<m;i++){
            for(int j= 0;j<n;j++){
                if(board[i][j] == word.charAt(0) && dfs(board,word,i,j,0)){
                    return true;
                }
            }
        }
        return false;
    }
}