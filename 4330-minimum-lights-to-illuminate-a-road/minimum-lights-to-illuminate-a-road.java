class Solution {
    public int minLights(int[] lights) {
        int arr[]=new int[lights.length];
        int rem=0,i;
        for(i=0;i<lights.length;i++){
            if(rem!=0){
                arr[i]=1;
                rem--;
            }
            else if(lights[i]!=0)
            arr[i]=1;
            rem=Math.max(rem,lights[i]);
        }
        for(i=lights.length-1;i>=0;i--){
            if(rem!=0){
                arr[i]=1;
                rem--;
            }
            else if(lights[i]!=0)
            arr[i]=1;
            rem=Math.max(rem,lights[i]);
        }
        int lastind=-1,ans=0;
       for(i=0;i<arr.length;i++){
        if(arr[i]==0)
        continue;
        int dist=i-lastind-1;
        lastind=i;
        if(dist>0)
        ans+=(int)Math.ceil((dist)/3.0);
       }
        int dist=i-lastind-1;
        if(dist>0)
        ans+=(int)Math.ceil((dist)/3.0);
        return ans;
    }
}