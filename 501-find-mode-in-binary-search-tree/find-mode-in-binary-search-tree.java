/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    HashMap<Integer,Integer> freq=new HashMap<>();
    int max=0;
    public int[] findMode(TreeNode root) {
        freq(root);
        List<Integer> keys = new ArrayList<>(freq.keySet());
    List<Integer> modes = new ArrayList<>();

    for (int i = 0; i < keys.size(); i++) {
        int key = keys.get(i);
        if (freq.get(key) == max) {
            modes.add(key);
        }
    }

    int[] arr = new int[modes.size()];
    for (int i = 0; i < modes.size(); i++) {
        arr[i] = modes.get(i);
    }
        return arr;
    }
    void freq(TreeNode root){
        if(root==null)
        return;
        freq.put(root.val,freq.getOrDefault(root.val,0)+1);
        max=Math.max(max,freq.get(root.val));
        freq(root.left);
        freq(root.right);
    }
}