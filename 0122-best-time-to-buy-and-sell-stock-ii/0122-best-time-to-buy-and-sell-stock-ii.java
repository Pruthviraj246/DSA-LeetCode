class Solution {
    // public int maxProfit(int[] prices) {
    //     // int n=prices.length;
    //     // int[][] dp=new int[n][2];
    //     // for(int i=0;i<n;i++){
    //     //     Arrays.fill(dp[i],-1);
    //     // }
    //     // return func(prices,0,1);
    //     // return mem(prices,0,1,dp);
    //     // return tab(prices);
    //     return space(prices);
    // }

    public int maxProfit(int[] prices) {
        int profit=0;

        for(int i=1; i<prices.length; i++){
            if(prices[i]>prices[i-1]){
                profit+=prices[i]-prices[i-1];

            }
        }
        return profit;
    }

    public int func(int[] prices,int i,int buy){
        //buy==1-> True 0->False
        if(i==prices.length){
            return 0;
        }

        int profit=0;
        if(buy==1){
            profit=Math.max(-prices[i]+func(prices,i+1,0),func(prices,i+1,1));
        }else{
            profit=Math.max(prices[i]+func(prices,i+1,1),func(prices,i+1,0));
        }
        return profit;
    }

    public int mem(int[] prices,int i,int buy,int[][] dp){
        //buy==1-> True 0->False
        if(i==prices.length){
            return 0;
        }
        if(dp[i][buy]!=-1) return dp[i][buy];
        int profit=0;
        if(buy==1){
            profit=Math.max(-prices[i]+mem(prices,i+1,0,dp),mem(prices,i+1,1,dp));
        }else{
            profit=Math.max(prices[i]+mem(prices,i+1,1,dp),mem(prices,i+1,0,dp));
        }
        dp[i][buy]=profit;
        return dp[i][buy];
    }

    public int tab(int[] prices){
        int n=prices.length;
        int[][] dp=new int[n+1][2];
        for(int i=0;i<2;i++){
            dp[n][i]=0;
        }
        int profit=0;
        for(int i=n-1;i>=0;i--){
            for(int j=0;j<2;j++){
                if(j==1){
                    profit=Math.max(-prices[i]+dp[i+1][0],dp[i+1][1]);
                }else{
                    profit=Math.max(prices[i]+dp[i+1][1],dp[i+1][0]);
                }
                dp[i][j]=profit;
            }
        }
        return dp[0][1];
    }

    public int space(int[] prices){
        int n=prices.length;
        int[] ahead=new int[2];
        for(int i=0;i<2;i++){
            ahead[i]=0;
        }
        int profit=0;
        for(int i=n-1;i>=0;i--){
            int[] cur=new int[2];
            for(int j=0;j<2;j++){
                if(j==1){
                    profit=Math.max(-prices[i]+ahead[0],ahead[1]);
                }else{
                    profit=Math.max(prices[i]+ahead[1],ahead[0]);
                }
                cur[j]=profit;
            }
            ahead=cur;
        }
        return ahead[1];
    }
}