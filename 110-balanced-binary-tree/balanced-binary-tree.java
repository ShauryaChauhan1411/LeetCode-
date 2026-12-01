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
    public boolean isBalanced(TreeNode root) {
        if(find(root)==-1)
        return false;
        return true;
    }
    int find(TreeNode root){
        if(root==null){
            return 0;
        }
        int hl=find(root.left);
        int hr=find(root.right);
        if(hl==-1||hr==-1)
        return -1;
        if(Math.abs(hl-hr)<=1){
            return Math.max(hl,hr)+1;
        }
        return -1;
    }
}