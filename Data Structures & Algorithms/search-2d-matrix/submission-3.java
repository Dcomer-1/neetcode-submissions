class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        /* 
        You binary search the first element of each row
        once you find the row, you perform another binary search within that
        row to find if the element exists  
        */

        for(int i = 0; i < matrix.length; i++){
            int l = 0, r = matrix[i].length - 1;
            while(l <= r ){
                int mid = l + (r-l) / 2;
                if(target == matrix[i][mid]){
                    return true;
                }else if (target > matrix[i][mid]){
                    l = mid + 1;
                }else{
                    r = mid - 1; 
                }
            }
        }
        return false;
    }
}
