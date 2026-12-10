class Solution {
    public int fib(int n) {
        ArrayList<Integer> dp=new ArrayList<>(Collections.nCopies(n+1,-1));
        // return func(n);
        return mem(n,dp);
    }

    public int func(int n){
        if(n<=1){
            return n;
        }
        return fib(n-1)+fib(n-2);
    }

    public int mem(int n,ArrayList<Integer> dp){
        if(n<=1){
            return n;
        }
        if(dp.get(n)!=-1) return dp.get(n);
        dp.set(n,fib(n-1)+fib(n-2));
        return dp.get(n); 
    }

    public int tab(int n){
        ArrayList<Integer> dp=new ArrayList<>(Collections.nCopies(n+1,0));
        dp.set(0,0);
        dp.set(1,1);
        for(int i=2;i<n;i++){
            dp.set(i,dp.get(i-1)+dp.get(i-2));
        }
        return dp.get(n-1);
    }
}