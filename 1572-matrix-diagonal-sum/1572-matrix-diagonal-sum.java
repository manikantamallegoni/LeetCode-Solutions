class Solution {
    public int diagonalSum(int[][] mat) {
        int sum=0;
        int n=mat.length;
        int j=n-1;
        for(int i=0; i<mat.length; i++){
            sum+=mat[i][i];
            if(i!=n-1-i){
            sum+=mat[i][n-1-i];
        }
        }
        
    
           
    
    
        
        return sum;
    }
}