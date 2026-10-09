class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int row=matrix.length;
        int col=matrix[0].length;
        int r=0;
        int c=row*col-1;
        while(r<=c){
            int mid=r+(c-r)/2;
            int curr = matrix[mid / col][mid % col];
            if(curr==target) return true;
            else if(curr>target) c=mid-1;
            else r=mid+1; 

        }
        return false;
    }
}