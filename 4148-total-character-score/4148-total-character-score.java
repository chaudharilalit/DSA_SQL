class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        HashMap<Character , Integer >c = new HashMap<>();
        for(int i=0 ; i<chars.length() ; i++){
          c.put(chars.charAt(i) , limits[i] );
        }
        
        HashMap<Character , Integer>w = new HashMap<>();
        for(int i=0 ; i< word.length() ; i++){
            w.put(word.charAt(i) , w.getOrDefault(word.charAt(i) , 0) + 1);
        }
        int score = 0;
        for(Map.Entry<Character , Integer >it : w.entrySet()){
            char key = it.getKey();
            int value = it.getValue();
            if(c.containsKey(key) && value>= c.get(key)){
                score = score + c.get(key);
            }
            else if(c.containsKey(key) && value < c.get(key)){
                score = score + value;
            }
            else continue;
        }
        return score;
    }
}