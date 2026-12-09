class Solution {
    public int numIslands(char[][] gridc) {
        int c=1;
        int grid[][]=new int[gridc.length][gridc[0].length];
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(gridc[i][j]=='0')
                grid[i][j]=0;
                else
                grid[i][j]=1;
            }
        }
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==1){
                    grid[i][j]=c++;
                }
            }
        }
        ArrayList<ArrayList<Integer>> nb=new ArrayList<>();
        for(int i=0;i<c;i++){
            ArrayList<Integer> ar=new ArrayList<>();
            nb.add(ar);
        }
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==0)
                continue;
                 if(i!=0&&grid[i-1][j]!=0){
                    nb.get(grid[i][j]).add(grid[i-1][j]);
                 }
                 if(j!=0&&grid[i][j-1]!=0){
                    nb.get(grid[i][j]).add(grid[i][j-1]);
                 }
                 if(i!=grid.length-1&&grid[i+1][j]!=0){
                    nb.get(grid[i][j]).add(grid[i+1][j]);
                 }
                 if(j!=grid[0].length-1&&grid[i][j+1]!=0){
                    nb.get(grid[i][j]).add(grid[i][j+1]);
                 }
            }
        }
        int count=0;
        int visited[]=new int[c];
        for(int i=1;i<c;i++){
            if(visited[i]==1)
            continue;
            count++;
            Queue<Integer> q=new LinkedList<>();
            q.add(i);
            visited[i]=1;
            while(!q.isEmpty()){
                int curr=q.poll();
                for(int j=0;j<nb.get(curr).size();j++){
                    if(visited[nb.get(curr).get(j)]==1)
                    continue;
                    visited[nb.get(curr).get(j)]=1;
                    q.add(nb.get(curr).get(j));
                }
            }
        }
        return count;
    }
}