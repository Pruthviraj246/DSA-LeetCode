class Solution {
    public int minDistance(String word1, String word2) {
        // int n=word1.length();
        // int m=word2.length();
        // int[][] dp=new int[n][m];
        // for(int i=0;i<n;i++){
        //     Arrays.fill(dp[i],-1);
        // }
        // return func(word1,word2,n-1,m-1);
        // return mem(word1,word2,n-1,m-1,dp);
        return space(word1,word2);
    }

    public int func(String s, String t,int i,int j){
        if(i<0) return j+1;
        if(j<0) return i+1;

        if(s.charAt(i)==t.charAt(j)) return func(s,t,i-1,j-1);
        return 1+Math.min(func(s,t,i-1,j),Math.min(func(s,t,i-1,j-1),func(s,t,i,j-1)));
    }

    public int mem(String s, String t,int i,int j,int[][] dp){
        if(i<0) return j+1;
        if(j<0) return i+1;
        if(dp[i][j]!=-1) return dp[i][j];
        if(s.charAt(i)==t.charAt(j)) return dp[i][j]=mem(s,t,i-1,j-1,dp);
        dp[i][j]=1+Math.min(mem(s,t,i-1,j,dp),Math.min(mem(s,t,i-1,j-1,dp),mem(s,t,i,j-1,dp)));
        return dp[i][j];
    }

    public int tab(String s, String t){
        int n=s.length();
        int m=t.length();
        int[][] dp=new int[n+1][m+1];
        for(int i=0;i<=n;i++){
            dp[i][0]=i;
        }
        for(int j=1;j<=m;j++){
            dp[0][j]=j;
        }
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                if(s.charAt(i-1)==t.charAt(j-1)){
                    dp[i][j]=dp[i-1][j-1];
                }else{
                    dp[i][j]=1+Math.min(dp[i-1][j],Math.min(dp[i-1][j-1],dp[i][j-1]));
                }
            }
        }
        return dp[n][m];
    }

    public int space(String s, String t){
        int n=s.length();
        int m=t.length();
        int[] prev=new int[m+1];
        prev[0]=0;
        for(int j=1;j<=m;j++){
            prev[j]=j;
        }
        for(int i=1;i<=n;i++){
            int[] cur=new int[m+1];
            cur[0]=i;
            for(int j=1;j<=m;j++){
                if(s.charAt(i-1)==t.charAt(j-1)){
                    cur[j]=prev[j-1];
                }else{
                    cur[j]=1+Math.min(prev[j],Math.min(prev[j-1],cur[j-1]));
                }
            }
            prev=cur;
        }
        return prev[m];
    }
}