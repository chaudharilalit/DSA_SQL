class Solution {
    public double findMaxAverage(int[] nums, int k) {
        if(nums.length == 1) return nums[0];
        int left = 0;
        int right = 0;
        double sum = 0;
        while(right < k ){
            sum = sum + nums[right];
            right++;
        }
        double avg = (double)sum / k ;
        double mavg = avg;

        while(right < nums.length && left < nums.length){
            sum += nums[right];
            sum -= nums[left];
            avg = sum / k;
            mavg = Math.max(avg , mavg);
            left++;
            right++;
        }
        return mavg;
    }
}