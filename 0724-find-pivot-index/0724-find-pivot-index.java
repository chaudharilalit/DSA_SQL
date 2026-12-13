class Solution {
    public int pivotIndex(int[] nums) {
        int leftsum = 0;
        int totalsum  = 0;
        int rightsum = 0;
        for(int i=0 ; i<nums.length ; i++){
            totalsum = totalsum + nums[i];
        }
        for(int i=0 ; i<nums.length ; i++){
           rightsum = totalsum - leftsum - nums[i];
            if(leftsum == rightsum ){
            return i;
           }
           leftsum = leftsum + nums[i];
          
        }
        return -1;
    }
}