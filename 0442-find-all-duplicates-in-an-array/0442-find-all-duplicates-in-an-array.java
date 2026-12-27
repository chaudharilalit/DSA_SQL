class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        ArrayList<Integer>list = new ArrayList<>();

        for(int i=0 ; i<nums.length ; i++){
            int key = nums[i];
            if( nums[Math.abs(key) - 1 ] > 0){
            nums[Math.abs(key) - 1 ] = -nums[Math.abs(key) - 1 ];
            }
            else list.add(Math.abs(key));
        }
        return list;
    }
}