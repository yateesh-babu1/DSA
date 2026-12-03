class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer>hm=new HashMap<>();
      //  hm.put(0,1);
        int count=0;
        int pre[]=new int[nums.length];
        pre[0]=nums[0];
        for(int i=1;i<nums.length;i++){
            pre[i]=nums[i]+pre[i-1];
        }
        for(int i=0;i<pre.length;i++){
           if(pre[i]==k){
             count++;
           }
                int key=pre[i]-k;
                if(hm.containsKey(key)){
                    count+=hm.get(key);
                }
          
                    hm.put(pre[i],hm.getOrDefault(pre[i],0)+1);
                
            
        }
        return count;
    }
}