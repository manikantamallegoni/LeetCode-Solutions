class Solution {
    public int[][] matrixReshape(int[][] mat, int r, int c) {

        int m=mat.length;
        int n=mat[0].length;
        int[][] R= new int[r][c];
        if(m*n!= r*c){
            return mat;
        }
    

        for(int i=0; i<m; i++){




            for(int j=0;j<n;   j++){
                int index=i*n+j;
                int newRow=index/c;
                int newCol=index%c;

            R[newRow][newCol]=mat[i][j];
            }
        }

        return R;
    }
}