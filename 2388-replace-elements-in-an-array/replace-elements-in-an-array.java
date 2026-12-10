class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> ht=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            ht.put(nums[i],i);
        }
        for(int i=0;i<operations.length;i++){
            int ind=ht.get(operations[i][0]);
            ht.remove(operations[i][0]);
            nums[ind]=operations[i][1];
            ht.put(operations[i][1],ind);
        }
        return nums;
    }
}