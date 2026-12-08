class Solution {
    public int rob(int[] money) {
        int n=money.length;
        List<Integer> dp1=new ArrayList<>(Collections.nCopies(n+1,-1));
        List<Integer> dp2=new ArrayList<>(Collections.nCopies(n+1,-1));
        if(n==1) return money[0];
        int first=mem(money,1,money.length-1,dp1);
        int second=mem(money,0,money.length-2,dp2);
        return Math.max(first,second);
    }

    public int func(int[] money,int start,int end){
        if(end==start) return money[end];
        if(end<start) return 0;
        int pick=money[end]+func(money,start,end-2);
        int notPick=func(money,start,end-1);
        return Math.max(pick,notPick);
    }

    public int mem(int[] money,int start,int end,List<Integer> dp){
        if(end==start) return money[end];
        if(end<start) return 0;
        if(dp.get(end)!=-1) return dp.get(end);
        int pick=money[end]+mem(money,start,end-2,dp);
        int notPick=mem(money,start,end-1,dp);
        dp.set(end,Math.max(pick,notPick));
        return dp.get(end); 
    }
}