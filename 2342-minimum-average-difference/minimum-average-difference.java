class Solution {
    public int minimumAverageDifference(int[] nums) {
       long pre[]=new long[nums.length];
       int l=nums.length,ans=0;
       double min=Double.MAX_VALUE,avg_diff ;
       pre[0]=nums[0];
       for(int i=1;i<l;i++) 
       pre[i]=pre[i-1]+nums[i];
       for(int i=0;i<l;i++)
       {
        if(i==l-1)
        avg_diff=(pre[i]/(i+1));
        else
        avg_diff=Math.abs((pre[i]/(i+1))-((pre[l-1]-pre[i])/(l-i-1)));

        if(min>avg_diff)
        {
         ans=i;
         min=avg_diff;
        }
       }
       return ans;
    }
}