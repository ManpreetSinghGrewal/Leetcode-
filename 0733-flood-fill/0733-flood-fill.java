class Solution {
    public static boolean isSafe(int newi,int newj,int m,int n){
        return(newi>=0 && newi<m && newj>=0 && newj<n);
    }

    public static void dfs(int sr,int sc,int[][] image,int oc,int color,int m,int n){
        image[sr][sc] = color;
        int dirs[][] = {{-1,0},{1,0},{0,1},{0,-1}};
        for(int k= 0;k<4;k++){
            int newi = sr +dirs[k][0];
            int newj = sc + dirs[k][1];
            if(isSafe(newi,newj,m,n) && image[newi][newj] == oc){
                dfs(newi,newj,image,oc,color,m,n);
            }
        }
    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int oc = image[sr][sc];
        if(oc == color)return image;
        int m = image.length;
        int n = image[0].length;

        dfs(sr,sc,image,oc,color,m,n);
        return image;
    }
}