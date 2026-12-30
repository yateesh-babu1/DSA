class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int i=0;i<bulbs.size();i++){
            hm.put(bulbs.get(i),hm.getOrDefault(bulbs.get(i),0)+1);
        }
        ArrayList<Integer>ans=new ArrayList<>();
        for(int i: hm.keySet()){
            if(hm.get(i)%2!=0) ans.add(i);
        }
        Collections.sort(ans);
        return ans;
    }
}