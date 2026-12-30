class Solution {
    public int xorAllNums(int[] nums1, int[] nums2) {
        int a=nums1.length;
        int b=nums2.length;
        if(a%2==0 && b%2==0) return 0;
        if(a%2!=0 && b%2==0) return xor(nums2);
        if(a%2==0 && b%2!=0) return xor(nums1);
        return xor(nums1)^xor(nums2);
    }
    public int xor(int[]arr){
        int ans=0;
        for(int i=0;i<arr.length;i++){
            ans^=arr[i];
        }
        return ans;
    }
}