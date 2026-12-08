class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Stack<Integer>st=new Stack<>();
        int ans[]=new int[nums1.length];
        // Arrays.Fill(ans,-1);
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int i=0;i<nums2.length;i++){
            while(!st.isEmpty() && nums2[i]>nums2[st.peek()]){
                int ind=st.pop();
                hm.put(nums2[ind],nums2[i]);
            }
            st.push(i);
        }
        while(!st.isEmpty()){
            int ind=st.pop();
            hm.put(nums2[ind],-1);
        }
        for(int i=0;i<ans.length;i++){
            ans[i]=hm.get(nums1[i]);
        }
        return ans;
    }
}