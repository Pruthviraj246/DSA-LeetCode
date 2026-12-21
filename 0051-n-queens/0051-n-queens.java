class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans=new ArrayList<>();
        char[][] board=new char[n][n];
        for(int i=0;i<n;i++){
            Arrays.fill(board[i],'.');
        }
        queen(0,ans,n,board);
        return ans;
    }

    public boolean isSafe(int i,int j,List<List<String>> ans,int n,char[][] board){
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
        //left-down
        // int row=i;
        // int col=j;
        // while(row>0 && col>0 && row<n && col<n){
        //     if(ans.get(row).get(col)=='Q') return false;
        //     row++;
        //     col--;
        // }
        //right-up
        row=i-1;
        col=j+1;
        while(row>=0 && col>=0 && row<n && col<n){
            if(board[row][col]=='Q') return false;
            row--;
            col++;
        }
        //right-down
        // int row=i;
        // int col=j;
        // while(row>0 && col>0 && row<n && col<n){
        //     if(ans.get(row).get(col)=='Q') return false;
        //     row++;
        //     col++;
        // }
        return true;
    }

    public void queen(int i,List<List<String>> ans,int n,char[][] board){
        if(i>=n){
            List<String> inner=new ArrayList<>();
            for(int k=0;k<n;k++){
                inner.add(new String(board[k]));
            }
            ans.add(inner);
            return;
        }
        for(int k=0;k<board[0].length;k++){
            if(isSafe(i,k,ans,n,board)){
                board[i][k]='Q';
                queen(i+1,ans,n,board);
                board[i][k]='.';
            }
        }
    }
}