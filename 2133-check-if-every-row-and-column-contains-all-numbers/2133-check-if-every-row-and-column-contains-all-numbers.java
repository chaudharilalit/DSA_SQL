class Solution {
    public boolean checkValid(int[][] matrix) {
        int n = matrix.length;
       
        for(int i=0 ; i<n ; i++){
             int row[] = new int[n];
             int column[] = new int[n];
            for(int j=0 ; j<n ; j++){
                 int ele1 = matrix[i][j];
                 int ele2 = matrix[j][i];
                 row[ele1 - 1 ]++;
                 column[ele2 - 1]++;
            }
            for(int k=0 ; k<n ; k++){
                if(row[k] == 1 && column[k] == 1){
                    continue;
                }
                else return false;
            }
        }
        return true;
    }
}