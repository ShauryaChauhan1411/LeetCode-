/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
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
    public TreeNode sortedListToBST(ListNode head) {
        List<Integer> ls=new ArrayList<Integer>();
        while(head!=null){
            ls.add(head.val);
            head=head.next;
        }
        if(ls.size()==0)
        return null;
        TreeNode ans=find(-1,ls.size(),ls);
        return ans;
    }
    TreeNode find(int start,int end,List<Integer> ls){
        int mid=(start+end)/2;
        TreeNode node=new TreeNode(ls.get(mid));
        if(start+1==end||start==end)
        return null;
        node.left=find(start,mid,ls);
        node.right=find(mid,end,ls);
        return node;
    }
}