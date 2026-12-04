class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
      int c=0;
    int pre[]=new int[nums.length];
    pre[0]=nums[0];
    for(int i=1;i<nums.length;i++){
        pre[i]=nums[i]+pre[i-1];
    }
    HashMap<Integer,Integer>hm=new HashMap<>();
    for(int i=0;i<nums.length;i++){
        if(pre[i]==goal){
            c++;
        }
        int key=pre[i]-goal;
        if(hm.containsKey(key)){
            c+=hm.get(key);
        }
        hm.put(pre[i],hm.getOrDefault(pre[i],0)+1);
    }
    return c; 
        
    }
}
