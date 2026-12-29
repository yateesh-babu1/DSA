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
        HashMap<Integer,Integer>hm=new HashMap<>();
        ArrayList<Integer>ans=new ArrayList<>();
    public int[] findMode(TreeNode root) {
        traverse(root);
        int max=0;
        for(int i:hm.values()){
            if(i>max) max=i;
        }
        for(Map.Entry<Integer,Integer> entry: hm.entrySet()){
            if(entry.getValue()==max) ans.add(entry.getKey());
        }
        int a[]=new int[ans.size()];
        for(int i=0;i<ans.size();i++){
            a[i]=ans.get(i);
        }
        return a;
        }
    public void traverse(TreeNode temp){
        if(temp==null) return;
        hm.put(temp.val,hm.getOrDefault(temp.val,0)+1);
        traverse(temp.left);
        traverse(temp.right);
    }
}
    // public void traverse(TreeNode root,int val){
    //     if(root==null) return null;
    //     if(val<root.val){
    //         return traverse(root.left,val)''
    //     }
    //     if(val>root.val){
    //         return traverse(root.right,val);
    //     }

    // }