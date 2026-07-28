class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans =new ArrayList<>();
        char[][] board=new char[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                board[i][j]='.';
            }
        }
        nQueen(0,board,ans);
        return ans;
    }

    public static void nQueen(int row,char[][] board,List<List<String>> ans){
        if(row==board.length){
            ans.add(construct(board));
            return;
        }
        for(int col=0;col<board.length;col++){
            if(safe(board,row,col)){
                board[row][col]='Q';
                nQueen(row+1,board,ans);
                board[row][col]='.';
            }
        }

    }

    public static List<String> construct(char[][] board){
        List<String> temp=new ArrayList<>();
        for(char[] row : board){
            temp.add(new String(row));
        }
        return temp;
    }

    public static boolean safe(char[][] board ,int row,int col){
        for(int i=0;i<row;i++){
            if(board[i][col]=='Q'){
                return false;
            }
        }

        for(int i=row-1,j=col-1;i>=0 && j>=0;i--,j--){
            if(board[i][j]=='Q'){
                return false;
            }
        }

        for(int i=row-1,j=col+1;i>=0 && j<board.length;i--,j++){
            if(board[i][j]=='Q'){
                return false;
            }
        }

        return true;

    }

}