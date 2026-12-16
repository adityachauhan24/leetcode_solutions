class Solution {
    public void rotate(int[][] matrix) {

        for(int i=0;i<matrix.length;i++){
            for(int j=i+1;j<matrix.length;j++){
                int temp=matrix[i][j];
                matrix[i][j]=matrix[j][i];
                matrix[j][i]=temp;
            }
        }

        for(int i=0;i<matrix.length;i++){
            int st=0;
            int en=matrix.length-1;
            while(st<en){
                int temp=matrix[i][st];
                matrix[i][st]=matrix[i][en];
                matrix[i][en]=temp;
                st++;
                en--;
            }
        }
        
        
        
    }
}