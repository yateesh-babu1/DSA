class Solution {
    public long maxProduct(int[] nums) {
        for(int i=0;i<nums.length;i++){
            nums[i]=Math.abs(nums[i]);
        }
      Arrays.sort(nums);
      Long max=(long)nums[nums.length-2];
      Long min=(long)nums[nums.length-1];;
      return Math.abs(max*min*100000);
    }
}