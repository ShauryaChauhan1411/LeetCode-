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
    ArrayList<String> ans=new ArrayList<>();
    public List<String> binaryTreePaths(TreeNode root) {
        find(root,"");
        return ans;
    }
    void find(TreeNode node,String curr){
        if(node==null)
        return;
        curr+=String.valueOf(node.val);
        if(node.right==null&&node.left==null){
            ans.add(curr);
            return;
        }
        if(node.left!=null){
            find(node.left,curr+"->");
        }
        if(node.right!=null){
            find(node.right,curr+"->");
        }
        return;
    }
}