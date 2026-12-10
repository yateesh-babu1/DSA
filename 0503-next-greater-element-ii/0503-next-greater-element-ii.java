class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n=nums.length;
        ArrayList<Integer>ans=new ArrayList<>();
        Stack<Integer>st=new Stack<>();
        for(int i=0;i<2*n;i++){
            ans.add(nums[i%n]);
        }
        Arrays.fill(nums,-1);
        for(int i=0;i<ans.size();i++){
            while(!st.isEmpty() && ans.get(i)>ans.get(st.peek())){
                nums[st.peek()%n]=ans.get(i);
                st.pop();
            }
            st.push(i);
        }
        return nums;
    }
}