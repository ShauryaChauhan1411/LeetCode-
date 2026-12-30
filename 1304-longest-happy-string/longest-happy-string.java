class Solution {
    public String longestDiverseString(int a, int b, int c) {
        int arr[][]={{0,a},{1,b},{2,c}};
        int last=-1;
        Arrays.sort(arr, (x, y) -> Integer.compare(x[1], y[1]));
        StringBuilder ans=new StringBuilder();
        while(arr[2][1]!=0){
                 char ch;
                int n=2;
                if(last!=arr[2][0]){
                    if(arr[2][0]==2)
                    ch='c';
                    else if(arr[2][0]==1)
                    ch='b';
                    else
                    ch='a';
                    last=arr[2][0];
                }
                else if(arr[1][1]!=0){
                    n=1;
                    if(arr[1][0]==2)
                    ch='c';
                    else if(arr[1][0]==1)
                    ch='b';
                    else
                    ch='a';
                    last=arr[1][0];
                }
                else 
                return ans.toString();
                if(n==2){
                if(arr[2][1]>=2){
                    ans.append(ch);
                    ans.append(ch);
                    arr[2][1]-=2;
                }
                else{
                    ans.append(ch);
                    arr[2][1]-=1;
                }
                }
                if(n==1){
                    ans.append(ch);
                    arr[1][1]-=1;
                }
                Arrays.sort(arr, (x, y) -> Integer.compare(x[1], y[1]));
        }
        return ans.toString();
    }
}