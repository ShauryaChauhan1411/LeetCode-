class Solution {
    public int findCircleNum(int[][] isConnected) {
        ArrayList<ArrayList<Integer>> nb=new ArrayList<>();
        int n=isConnected.length;
        for(int i=0;i<n;i++){
            ArrayList<Integer> ar=new ArrayList<>();
            nb.add(ar);
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(isConnected[i][j]==1)
                nb.get(i).add(j);
            }
        }
        int visited[]=new int[n];
        int count=0;
        for(int i=0;i<n;i++){
            if(visited[i]==1)
            continue;
            count++;
            Queue<Integer> q=new LinkedList<Integer>();
            q.add(i);
            visited[i]=1;
            while(!q.isEmpty()){
                int curr=q.poll();
                for(int j=0;j<nb.get(curr).size();j++){
                    if(visited[nb.get(curr).get(j)]==1)
                    continue;
                    else
                    {
                        q.add(nb.get(curr).get(j));
                        visited[nb.get(curr).get(j)]=1;
                    }
                }
            } 
        }
        return count;
    }
}