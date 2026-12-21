class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        int[] arr1 = new int[26];
        int[] arr2 = new int[26];

        for (int i = 0; i < ransomNote.length(); i++) {
            char ch = ransomNote.charAt(i);
            int pos = ch - 'a';
            arr1[pos]++;
        }

        for (int i = 0; i < magazine.length(); i++) {
            char ch = magazine.charAt(i);
            int pos = ch - 'a';
            arr2[pos]++;
        }
    
            for (int i = 0 ; i < 26 ; i++) {
                if (arr1[i] > arr2[i]) {
                    return false;
                }
            }
        return true;
}}