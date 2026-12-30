class Solution {
    public int[] singleNumber(int[] nums) {
        int ans=0;
        for(int i=0;i<nums.length;i++){
            ans^=nums[i];
        }
        int xor=0;
        int bit=(ans)&(-ans);
        for(int num:nums){
            if((bit&num)==0){
                xor^=num;
            } 
        }
        return new int[]{xor,xor^ans};
    }
}