class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character , Integer> map = new HashMap<>();
        for(int i=0 ; i< s.length() ; i++){
            map.put(s.charAt(i) , map.getOrDefault(s.charAt(i) , 0) + 1);
        }

        int remove = map.size() - k ;
        if(remove == 0) return 0;
        int score = 0;
        ArrayList<Integer>list = new ArrayList<>(map.values());
        Collections.sort(list);
        for(int i=0 ; i<remove ; i++){
            score = score + list.get(i);
        }
        return score;
    }
}