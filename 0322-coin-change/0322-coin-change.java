class Solution {
    public int coinChange(int[] coins, int amount) {
        int n=coins.length;
        int[][] dp=new int[n][amount+1];
        for(int i=0;i<n;i++){
            for(int j=0;j<amount+1;j++){
                dp[i][j]=-1;
            }
        }
        // int ans=func(coins,amount,n-1);
        // int ans=mem(coins,amount,n-1,dp);
        // int ans=tab(coins,amount);
        int ans=space(coins,amount);
        if(ans>=(int)1e9) return -1;
        return ans;
    }

    public int func(int[] coins, int amount,int ind){
        int n=coins.length;
        if(ind==0){
            if(amount%coins[0]==0) return amount/coins[0];
            else return (int)1e9;
        }

        int nottake=func(coins,amount,ind-1);
        int take=(int)1e9;
        if(amount>=coins[ind]){
            take=1+func(coins,amount-coins[ind],ind);
        }
        return Math.min(take,nottake);
    }

    public int mem(int[] coins, int amount,int ind,int[][] dp){
        int n=coins.length;
        if(ind==0){
            if(amount%coins[0]==0) return amount/coins[0];
            else return (int)1e9;
        }
        if(dp[ind][amount]!=-1) return dp[ind][amount];
        int nottake=mem(coins,amount,ind-1,dp);
        int take=(int)1e9;
        if(amount>=coins[ind]){
            take=1+mem(coins,amount-coins[ind],ind,dp);
        }
        dp[ind][amount]=Math.min(take,nottake);
        return dp[ind][amount];
    }

    public int tab(int[] coins, int amount){
        int n=coins.length;
        int[][] dp=new int[n][amount+1];
        for(int i=0;i<n;i++){
            for(int j=0;j<amount+1;j++){
                dp[i][j]=0;
            }
        }

        for(int i=0;i<=amount;i++){
            if(i%coins[0]==0){
                dp[0][i]=i/coins[0];
            }else{
                dp[0][i]=(int)1e9;
            }
        }

        for(int i=1;i<n;i++){
            for(int j=0;j<=amount;j++){
                int nottake=dp[i-1][j];
                int take=(int)1e9;
                if(j>=coins[i]){
                    take=1+dp[i][j-coins[i]];
                }
                dp[i][j]=Math.min(take,nottake);
            }
        }
        return dp[n-1][amount];
    }

    public int space(int[] coins, int amount){
        int n=coins.length;
        int[] prev=new int[amount+1];
        for(int i=0;i<=amount;i++){
            if(i%coins[0]==0){
                prev[i]=i/coins[0];
            }else{
                prev[i]=(int)1e9;
            }
        }

        for(int i=1;i<n;i++){
            int[] cur=new int[amount+1];
            for(int j=0;j<=amount;j++){
                int nottake=prev[j];
                int take=(int)1e9;
                if(j>=coins[i]){
                    take=1+cur[j-coins[i]];
                }
                cur[j]=Math.min(take,nottake);
            }
            prev=cur;
        }
        return prev[amount];
    }
}