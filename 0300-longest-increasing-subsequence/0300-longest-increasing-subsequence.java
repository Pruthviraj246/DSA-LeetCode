class Solution {
    public int lengthOfLIS(int[] nums) {
        // int n=nums.length;
        // int[][] dp=new int[n][n+1];
        // for(int i=0;i<n;i++){
        //     Arrays.fill(dp[i],-1);
        // }
        // return func(nums,0,-1);
        // return mem(nums,0,-1,dp);
        return space(nums);
    }

    public int func(int[] nums,int i,int prev){
        if(i==nums.length) return 0;

        int len=func(nums,i+1,prev);
        if(prev==-1 || nums[i]>nums[prev]){
            len=Math.max(len,1+func(nums,i+1,i));
        }
        return len;
    }

    public int mem(int[] nums,int i,int prev,int[][] dp){
        if(i==nums.length) return 0;
        if(dp[i][prev+1]!=-1) return dp[i][prev+1];
        int len=mem(nums,i+1,prev,dp);
        if(prev==-1 || nums[i]>nums[prev]){
            len=Math.max(len,1+mem(nums,i+1,i,dp));
        }
        dp[i][prev+1]=len;
        return dp[i][prev+1];
    }

    public int tab(int[] nums){
        int n=nums.length;
        int[][] dp=new int[n+1][n+1];
        for(int i=n-1;i>=0;i--){
            for(int j=i-1;j>=-1;j--){
                int len=dp[i+1][j+1];
                if(j==-1 || nums[i]>nums[j]){
                    len=Math.max(len,1+dp[i+1][i+1]);
                }
                dp[i][j+1]=len;
            }
        }
        return dp[0][0];
    }

    public int space(int[] nums){
        int n=nums.length;
        int[] ahead=new int[n+1];
        for(int i=n-1;i>=0;i--){
            int[] cur=new int[n+1];
            for(int j=i-1;j>=-1;j--){
                int len=ahead[j+1];
                if(j==-1 || nums[i]>nums[j]){
                    len=Math.max(len,1+ahead[i+1]);
                }
                cur[j+1]=len;
            }
            ahead=cur;
        }
        return ahead[0];
    }
}