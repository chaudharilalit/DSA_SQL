class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer , Integer>map = new HashMap<>();
        ArrayList<Integer>list = new ArrayList<>();
        for(int i=0 ; i < bulbs.size() ; i++){
            map.put(bulbs.get(i)  , map.getOrDefault(bulbs.get(i) , 0) + 1);
        }
        for(Map.Entry<Integer , Integer>it : map.entrySet()){
            int key = it.getKey();
            int value = it.getValue();
            if(value % 2 == 0) {}
            else list.add(key);
        }
        Collections.sort(list);
        return list;
    }
}