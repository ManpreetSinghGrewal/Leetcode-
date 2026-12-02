class Solution {
    public static void dfs(int sr,int sc, int m, int n, int[][]image,int color,int oc){
        if (sr < 0 || sr >= m || sc < 0 || sc >= n || image[sr][sc] != oc) {
            return;
        }
        image[sr][sc] = color;
        dfs(sr+1,sc,m,n,image,color,oc);
        dfs(sr-1,sc,m,n,image,color,oc);
        dfs(sr,sc-1,m,n,image,color,oc);
        dfs(sr,sc+1,m,n,image,color,oc);

    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int m = image.length;
        int n = image[0].length;
        int oc = image[sr][sc];
        if(oc == color)return image;
        dfs(sr,sc,m,n,image,color,oc);
        return image;

    }
}