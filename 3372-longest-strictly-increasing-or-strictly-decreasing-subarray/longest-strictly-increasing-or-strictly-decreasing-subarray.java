class Solution {
    public int longestMonotonicSubarray(int[] nums) {
        int ans=0,c=1;
        for(int i=1;i<nums.length;i++){
            if(nums[i]<nums[i-1])
            c++;
            else{
                ans=Math.max(ans,c);
                c=1;
            }
        }
        ans=Math.max(ans,c);
        c=1;
        for(int i=1;i<nums.length;i++){
            if(nums[i]>nums[i-1])
            c++;
            else{
                ans=Math.max(ans,c);
                c=1;
            }
        }
        ans=Math.max(ans,c);
        return ans;
    }
}