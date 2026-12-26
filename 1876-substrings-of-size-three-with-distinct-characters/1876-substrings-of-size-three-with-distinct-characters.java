class Solution {
    public int countGoodSubstrings(String s) {
        if(s.length() < 3) return 0;
        int left = 0;
        int right = 0;
        int count = 0;
        int arr[] = new int[26];
        while(right < 3){
           char ch = s.charAt(right);
           arr[ch - 'a']++;
           right++;
        }
        boolean flag = true;
        for(int i=0 ; i<26 ; i++){
           if(arr[i] > 1) flag = false;
        }
        if(flag == true) count++;

        while(right < s.length() ){
             char lh = s.charAt(left);
             char rh = s.charAt(right);
             arr[lh - 'a']--;
             arr[rh -'a']++;
             left++;
             right++;
             boolean lag = true;
             for(int i=0 ; i<26 ; i++){
             if(arr[i] > 1) lag = false;
             }
            if(lag == true) count++;
        }
        return count;
    }
}