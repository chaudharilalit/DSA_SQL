class Solution {
    public int minimumRecolors(String blocks, int k) {
        int left = 0;
        int right = 0;
        int wcount = 0;
        int bcount = 0;
        while(right < k ){
            if(blocks.charAt(right) == 'W') wcount++;
            if(blocks.charAt(right) == 'B') bcount++;
            right++;
        }
     
        int min_wcount = wcount;

        while(right < blocks.length() ){
            if(blocks.charAt(left) == 'W') wcount--;
            if(blocks.charAt(left) == 'B') bcount--;
            left++;
            if(blocks.charAt(right) == 'W') wcount++;
            if(blocks.charAt(right) == 'B') bcount++;

            min_wcount = Math.min(min_wcount , wcount);
            
            right++;
        }
        return min_wcount;
    }
}