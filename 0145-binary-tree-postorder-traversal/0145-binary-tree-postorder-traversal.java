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
    public List<Integer> postorderTraversal(TreeNode root) {
          ArrayList<Integer>ans=new ArrayList<>();
        postorder(root,ans);
        return ans;
    }
    public void postorder(TreeNode temp,ArrayList<Integer> ans){
        if(temp==null) return;
        postorder(temp.left,ans);
        postorder(temp.right,ans);
        ans.add(temp.val);
    }
}