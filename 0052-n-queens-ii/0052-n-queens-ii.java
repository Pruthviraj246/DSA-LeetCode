class Solution {
    public int totalNQueens(int n) {
        char[][] board=new char[n][n];
        for(int i=0;i<n;i++){
            Arrays.fill(board[i],'.');
        }
        int ans=queen(0,n,board);
        return ans;
    }

    public boolean isSafe(int i,int j,int n,char[][] board){
        //Veritcal
        for(int k=0;k<i;k++){
            if(board[k][j]=='Q') return false;
        }
        //left-up
        int row=i-1;
        int col=j-1;
        while(row>=0 && col>=0 && row<n && col<n){
            if(board[row][col]=='Q') return false;
            row--;
            col--;
        }
        //right-up
        row=i-1;
        col=j+1;
        while(row>=0 && col>=0 && row<n && col<n){
            if(board[row][col]=='Q') return false;
            row--;
            col++;
        }
        return true;
    }

    public int queen(int i,int n,char[][] board){
        if(i>=n){
            return 1;
        }
        int ans=0;
        for(int k=0;k<board[0].length;k++){
            if(isSafe(i,k,n,board)){
                board[i][k]='Q';
                ans+=queen(i+1,n,board);
                board[i][k]='.';
            }
        }
        return ans;
    }
}