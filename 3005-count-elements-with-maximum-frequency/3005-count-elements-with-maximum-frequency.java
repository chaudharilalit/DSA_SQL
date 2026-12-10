class Solution {
    public int maxFrequencyElements(int[] nums) {
        HashMap<Integer,Integer>map = new HashMap<>();
        for(int i=0 ; i<nums.length ; i++){
            map.put(nums[i] , map.getOrDefault(nums[i] , 0) + 1);
        }
        int val = Integer.MIN_VALUE;
        int mkey = -1;
        int count = 0;
        for(Map.Entry<Integer,Integer>it : map.entrySet()){
            int key = it.getKey();
            int value = it.getValue();
            if(value >= val ){
                val = value;
            }
        }
       for(Map.Entry<Integer,Integer>it : map.entrySet()){
         int value = it.getValue();
         if(value == val){
            count = count + val;
         }
       }
       return count;
    }
}