class Solution {
    public int chalkReplacer(int[] chalk, int k) {
       long sum = 0;

       for(int i=0 ; i< chalk .length ; i++){
         sum = sum + chalk[i];
       }
       k =(int) (k % sum);
       long ans = 0;
       for(int i=0 ; i<chalk.length ; i++){
        ans = ans + chalk[i];
        if(ans <= k) continue;
        else return i;
       }
       return -1;
    }
}