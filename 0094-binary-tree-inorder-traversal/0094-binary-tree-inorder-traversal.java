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
        ArrayList<Integer>ans=new ArrayList<>();
    public List<Integer> inorderTraversal(TreeNode root) {
        if(root==null) return ans;
        inorder(root,ans);
       return ans;
    }
    public void inorder(TreeNode temp,ArrayList<Integer> ans){
        if(temp==null) return;
         inorder(temp.left,ans);
        ans.add(temp.val);
        inorder(temp.right,ans);
    }
}