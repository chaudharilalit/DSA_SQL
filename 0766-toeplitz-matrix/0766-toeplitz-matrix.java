class Solution {
    public boolean isToeplitzMatrix(int[][] matrix) {
        for(int i=0 ; i< matrix.length ; i++){
            for(int j=0 ; j<matrix[0].length ; j++){
               int ele = matrix[i][j];
               for(int k=i+1 ; k< matrix.length ; k++){
                  for(int l = j+1 ; l<matrix[0].length ; l++){
                    if( ((i-j) == (k-l)) && ele != matrix[k][l]){
                     return false;
                    }
                    
                  }
               }
            }
        }
        return true;
    }
}