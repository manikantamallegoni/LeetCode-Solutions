class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer> map=new HashMap<>();
    List<Integer> m=new ArrayList<>();
        for(int x:bulbs){
            map.put(x,map.getOrDefault(x,0)+1);
            
        }
       
       map.entrySet().removeIf(entry-> entry.getValue()%2==0);
       List<Integer> result = new ArrayList<>(map.keySet());
       Collections.sort(result);
       return result;
    

    }
}