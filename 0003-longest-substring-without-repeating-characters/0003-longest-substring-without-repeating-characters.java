class Solution {
    public int lengthOfLongestSubstring(String s) {
       int maxlength = 0;
        for(int i=0 ; i<s.length() ; i++){
            int[] arr = new int[256];
            int length = 0;
            for(int j=i ; j<s.length() ; j++){
                if( arr[s.charAt(j)] == 1 )break;
                else{
                arr[s.charAt(j)] = 1;
                length = j-i+1;
                maxlength= Math.max(maxlength , length);
                }
            }
        }
        return maxlength;
    }
}