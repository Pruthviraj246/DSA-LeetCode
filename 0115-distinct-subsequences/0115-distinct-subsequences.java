class Solution {
    public int numDistinct(String s, String t) {
        // int n=s.length();
        // int m=t.length();
        // int[][] dp=new int[n][m];
        // for(int i=0;i<n;i++){
        //     Arrays.fill(dp[i],-1);
        // }
        // return func(s,t,n-1,m-1);
        // return mem(s,t,n-1,m-1,dp);
        return space(s,t);
    }

    public int func(String s,String t,int i,int j){
        if(j<0) return 1;
        if(i<0) return 0;

        if(s.charAt(i)==t.charAt(j)){
            return func(s,t,i-1,j-1)+func(s,t,i-1,j);
        }
        return func(s,t,i-1,j);
    }

    public int mem(String s,String t,int i,int j,int[][] dp){
        if(j<0) return 1;
        if(i<0) return 0;
        if(dp[i][j]!=-1) return dp[i][j];
        if(s.charAt(i)==t.charAt(j)){
            return mem(s,t,i-1,j-1,dp)+mem(s,t,i-1,j,dp);
        }
        dp[i][j]=mem(s,t,i-1,j,dp);
        return dp[i][j];
    }

    public int space(String s, String t){
        int n=s.length();
        int m=t.length();
        int[] prev=new int[m+1];
        prev[0]=1;
        for(int j=1;j<=m;j++){
            prev[j]=0;
        }
        for(int i=1;i<=n;i++){
            int[] cur=new int[m+1];
            cur[0]=1;
            for(int j=1;j<=m;j++){
                if(s.charAt(i-1)==t.charAt(j-1)){
                    cur[j]=prev[j-1]+prev[j];
                }else{
                    cur[j]=prev[j];
                }
            }
            prev=cur;
        }
        return prev[m];
    }

    public int tab(String s, String t){
        int n=s.length();
        int m=t.length();
        int[][] dp=new int[n+1][m+1];
        for(int i=0;i<=n;i++){
            dp[i][0]=1;
        }
        for(int j=1;j<=m;j++){
            dp[0][j]=0;
        }
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                if(s.charAt(i-1)==t.charAt(j-1)){
                    dp[i][j]=dp[i-1][j-1]+dp[i-1][j];
                }else{
                    dp[i][j]=dp[i-1][j];
                }
            }
        }
        return dp[n][m];
    }
}