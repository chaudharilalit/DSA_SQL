class Solution {
    public int countGoodSubstrings(String s) {
        int count = 0;
        for(int i=0 ; i< s.length()-2 ; i++){
            int arr[] = new int[26];
            boolean flag = true;
            for(int j=i ; j < i+3 ; j++){
                char ch = s.charAt(j);
                arr[ch - 'a']++;
            }
            for(int j=0 ; j<26 ; j++){
                if(arr[j] > 1) flag = false;
            }
            
            if(flag == true)count++;
        }
        return count;
    }
}