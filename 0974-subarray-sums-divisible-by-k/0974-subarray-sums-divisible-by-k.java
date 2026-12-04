class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        int c=0;
        int pre[]=new int[nums.length];
        pre[0]=nums[0];
        for(int i=1;i<nums.length;i++){
            pre[i]=nums[i]+pre[i-1];
        }
        HashMap<Integer,Integer>hm=new HashMap<>();
        hm.put(0,1);
        for(int i=0;i<nums.length;i++){
            // if(pre[i]<0) pre[i]*=-1;
             int key=(pre[i]%k+k)%k;
             if(hm.containsKey(key)){
                c+=hm.get(key);
             }
             hm.put(key,hm.getOrDefault(key,0)+1);
        }
        return c;
    }
}