class Solution {
    public int findCenter(int[][] edges) {
        int arr[]=new int[edges.length+2];
        for(int i=0;i<edges.length;i++){
            arr[edges[i][0]]++;
            arr[edges[i][1]]++;
        }
        for(int i=0;i<arr.length;i++){
            if(arr[i]==edges.length)
            return i;
        }
        return 0;
    }
}