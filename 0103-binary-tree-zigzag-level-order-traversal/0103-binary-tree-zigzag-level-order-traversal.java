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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>>ans=new ArrayList<>();
        if(root==null) return ans;
        Deque<TreeNode>q=new ArrayDeque<>();
        int l=0;
        q.offer(root);
        while(!q.isEmpty()){
            int n=q.size();
            List<Integer>sub=new ArrayList<>();
            for(int i=0;i<n;i++){
                if(l%2==0){
                    TreeNode curr=q.pollLast();
                    sub.add(curr.val);
                    if(curr.left!=null) q.offerFirst(curr.left);
                    if(curr.right!=null) q.offerFirst(curr.right);
                }
                else{
                    TreeNode curr=q.pollFirst();
                    sub.add(curr.val);
                    if(curr.right!=null) q.offerLast(curr.right);
                    if(curr.left!=null) q.offerLast(curr.left);
                }
            }
            ans.add(sub);
            l++;
        }
        return ans;
    }
}