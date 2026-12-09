class Solution {
    public int removeDuplicates(int[] nums) {
       int left=0;
       int right = 1;
         while(left < nums.length && right <nums.length){
         if(nums[right] == nums[left]){
            right++;
         }
         else{
            left++;
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            right++;
         }
       }
       return left+1;
    }
}