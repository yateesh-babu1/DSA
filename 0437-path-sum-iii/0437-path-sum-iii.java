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
    int c=0;
    public int pathSum(TreeNode root, int targetSum) {
        if(root==null) return 0;
        // int c=0;
        check(root,0L,targetSum);
        pathSum(root.left,targetSum);
        pathSum(root.right,targetSum);
        return c;
    }
    public void check(TreeNode root,long sum,int targetSum){
        if(root==null) return;
        sum+=root.val;
        if(sum==targetSum) {
            c++;
            // sum=0;
            }
        // else if(sum>targetSum) sum=0;
        check(root.left,sum,targetSum);
        check(root.right,sum,targetSum);
    }
}