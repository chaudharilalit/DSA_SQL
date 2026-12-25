class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int left = 0;
        int right = 0;
        double sum = 0;
        int count = 0;
        while(right < k){
            sum = sum + arr[right];
            right++;
        }
        double avg = sum / k ;
        if(avg >= threshold) count++;
        
        while(right < arr.length){
            sum += arr[right];
            sum -= arr[left];
            avg = sum / k;
            if(avg >= threshold) count++;
            left++;
            right++;
        }
        return count;
    }
}