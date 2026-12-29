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
    ArrayList<List<Integer>> ans=new ArrayList<>();
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<Integer>a=new ArrayList<>();
        check(root,0,targetSum,a,ans);
            // ans.add(a);
            return ans;
    }
    public void check(TreeNode root,int sum,int targetSum,List<Integer>a,List<List<Integer>>ans){
        if(root==null) return;
        sum+=root.val;
        a.add(root.val);
        if(root.left==null && root.right==null){
            if(sum==targetSum){
            ans.add(new ArrayList<Integer>(a));
        }
    }
        check(root.left,sum,targetSum,a,ans);
        check(root.right,sum,targetSum,a,ans);
        a.remove(a.size()-1);
    }
}