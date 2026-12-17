class Solution {
    public int findSpecialInteger(int[] arr) {

        int n=arr.length;
        
        int qu=n/4;
        int m;
        for(int i=0; i<n-qu;i++){
            if(arr[i]==arr[i+qu]){
                return arr[i];
            }
        }
       
        return -1;

        
    }
}