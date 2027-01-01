class Solution {
    public int orangesRotting(int[][] grid) {
        int dep[][]=new int[grid.length][grid[0].length];
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==0)
                dep[i][j]=-1;
                else if(grid[i][j]==1)
                dep[i][j]=Integer.MAX_VALUE;
                else
                dep[i][j]=0;
            }
        }
        int max=0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(dep[i][j]==0)
                dfs(dep,new boolean[grid.length][grid[0].length],grid,i,j,0);
            }
        }
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(dep[i][j]==Integer.MAX_VALUE)
                return -1;
                max=Math.max(max,dep[i][j]);
            }
        }
        return max;
    }
    public static void dfs(int dep[][],boolean vis[][],int grid[][],int r,int c,int depth){
        int max=depth;
            if(r>0&&vis[r-1][c]==false&&grid[r-1][c]==1){
                vis[r-1][c]=true;
                dep[r-1][c]=Math.min(dep[r-1][c],depth+1);
                dfs(dep,vis,grid,r-1,c,depth+1);
                vis[r-1][c]=false;
            }
            if(r<grid.length-1&&vis[r+1][c]==false&&grid[r+1][c]==1){
                vis[r+1][c]=true;
                dep[r+1][c]=Math.min(dep[r+1][c],depth+1);
                dfs(dep,vis,grid,r+1,c,depth+1);
                vis[r+1][c]=false;
            }
            if(c>0&&vis[r][c-1]==false&&grid[r][c-1]==1){
                vis[r][c-1]=true;
                dep[r][c-1]=Math.min(dep[r][c-1],depth+1);
                dfs(dep,vis,grid,r,c-1,depth+1);
                vis[r][c-1]=false;
            }
            if(c<grid[0].length-1&&vis[r][c+1]==false&&grid[r][c+1]==1){
                vis[r][c+1]=true;
                dep[r][c+1]=Math.min(dep[r][c+1],depth+1);
                dfs(dep,vis,grid,r,c+1,depth+1);
                vis[r][c+1]=false;
            }
        }
    }
