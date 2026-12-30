class Solution {
    public int xorAllNums(int[] nums1, int[] nums2) {
        int a=nums1.length;
        int b=nums2.length;
        int ans=0;
        if(a%2==0 && b%2==0) return 0;
        if(a%2==0 && b%2!=0){
            ans=0;
        for(int i=0;i<a;i++){
            ans^=nums1[i];
            }
        }
        if(a%2!=0 && b%2==0){
            ans=0;
        for(int i=0;i<b;i++){
            ans^=nums2[i];
            }
        }
        if(a%2!=0 && b%2!=0){
            for(int i=0;i<a;i++){
                ans^=nums1[i];
            }
            for(int i=0;i<b;i++){
                ans^=nums2[i];
            }
        }
        return ans;
    }
}