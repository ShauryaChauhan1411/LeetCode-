class Solution {
    public int[] searchRange(int[] nums, int target) {
        int ind1=-1,ind2=-1,l=0,u=nums.length-1;
        while(l<=u){
            int mid=(l+u)/2;
            if(nums[mid]>target)
            u=mid-1;
            else if(nums[mid]<target)
            l=mid+1;
            else
            {
                ind1=mid;
                u=mid-1;
            }
        }
        l=0;
        u=nums.length-1;
        while(l<=u){
            int mid=(l+u)/2;
            if(nums[mid]>target)
            u=mid-1;
            else if(nums[mid]<target)
            l=mid+1;
            else
            {
                ind2=mid;
                l=mid+1;
            }
        }
       return new int[]{ind1,ind2};
    }
}