class Solution {
    public int minPathSum(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        int[][] dp=new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                dp[i][j]=-1;
            }
        }
        // return mem(grid,n-1,m-1,dp);
        // return tab(grid);
        return space(grid);
    }

    public int func(int[][] grid,int i,int j){
        if(i<0 || j<0) return Integer.MAX_VALUE;
        if(i==0 && j==0) return grid[0][0];
        int up=Integer.MAX_VALUE;
        if(i>0) up=grid[i][j]+func(grid,i-1,j);
        int left=Integer.MAX_VALUE;
        if(j>0) left=grid[i][j]+func(grid,i,j-1);
        return Math.min(up,left);
    }

    public int mem(int[][] grid,int i,int j,int[][] dp){
        if(i<0 || j<0) return Integer.MAX_VALUE;
        if(i==0 && j==0) return grid[0][0];
        if(dp[i][j]!=-1) return dp[i][j];
        int up=Integer.MAX_VALUE;
        if(i>0) up=grid[i][j]+mem(grid,i-1,j,dp);
        int left=Integer.MAX_VALUE;
        if(j>0) left=grid[i][j]+mem(grid,i,j-1,dp);
        dp[i][j]=Math.min(up,left);
        return dp[i][j];
    }
    
    public int tab(int[][] grid){
        int n=grid.length;
        int m=grid[0].length;
        int[][] dp=new int[n][m];
        dp[0][0]=grid[0][0];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(i==0 && j==0){
                    dp[i][j]=grid[i][j];
                }else{
                    int up=Integer.MAX_VALUE;
                    int left=Integer.MAX_VALUE;
                    if(i>0)
                        up=grid[i][j]+dp[i-1][j];
                    if(j>0)
                        left=grid[i][j]+dp[i][j-1];
                    dp[i][j]=Math.min(up,left);
                }
            }
        }
        return dp[n-1][m-1]; 
    }

    public int space(int[][] grid){
        int n=grid.length;
        int m=grid[0].length;
        int[] prev=new int[m];
        for(int i=0;i<n;i++){
            int[] cur=new int[m];
            for(int j=0;j<m;j++){
                if(i==0 && j==0){
                    cur[j]=grid[i][j];
                }else{
                    int up=Integer.MAX_VALUE;
                    int left=Integer.MAX_VALUE;
                    if(i>0)
                    up=grid[i][j]+prev[j];
                    if(j>0)
                    left=grid[i][j]+cur[j-1];
                    cur[j]=Math.min(up,left);
                }
            }
            prev=cur;
        }
        return prev[m-1];
    }
}