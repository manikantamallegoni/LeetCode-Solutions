class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> ans=new ArrayList<>();
        int top=0;
         int bottom=matrix.length-1;
         int left=0;
         int right=matrix[0].length-1;


         while(top<=bottom && left<=right){
            

            //,moving right

            for(int j=left;j<=right; j++){
                ans.add(matrix[top][j]);
            }
            top++;

            //moving downn

            for(int i=top; i<=bottom; i++){
                ans.add(matrix[i][right]);
            }
            right--;
            

            //moving left
            if(top<=bottom){
                for(int j=right; j>=left; j--){
                    ans.add(matrix[bottom][j]);
                }
                bottom--;
            }
            //moving Up

            if(left<=right){
                for(int i=bottom; i>=top; i--){
                    ans.add(matrix[i][left]);
                }
                left++;
            }

            
         }

         return ans;


        
    }
}