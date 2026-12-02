class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        HashMap<Integer,Integer> ht=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(ht.containsKey(nums[i])){
                if(Math.abs(ht.get(nums[i])-i)<=k)
                    return true;
                ht.put(nums[i],i);
            }
            ht.put(nums[i],i);
        }
        return false;
    }
}