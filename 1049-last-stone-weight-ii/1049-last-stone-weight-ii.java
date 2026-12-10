class Solution {
    public int lastStoneWeightII(int[] arr) {
        int n=arr.length;
        int total=0;
        for(int i=0;i<n;i++){
            total+=arr[i];
        }
        ArrayList<ArrayList<Integer>> dp=new ArrayList<>();
        for(int i=0;i<n;i++){
            dp.add(new ArrayList<>(Collections.nCopies(n+1,-1)));
        }
        // return func(arr,n,n-1,0,total);
        // return mem(arr,n,n-1,0,total,dp);
        // return tab(arr,n,total);
        return space(arr,n,total);
    }

    public int func(int[] arr,int n,int ind,int sum,int total){
        if(ind<0) return Math.abs(total-2*sum);
        int nottake=func(arr,n,ind-1,sum,total);
        int take=func(arr,n,ind-1,sum+arr[ind],total);
        return Math.min(take,nottake);
    }

    public int mem(int[] arr,int n,int ind,int sum,int total,ArrayList<ArrayList<Integer>> dp){
        if(ind<0) return Math.abs(total-2*sum);
        if(dp.get(ind).get(sum)!=-1) return dp.get(ind).get(sum);
        int nottake=func(arr,n,ind-1,sum,total);
        int take=func(arr,n,ind-1,sum+arr[ind],total);
        dp.get(ind).set(sum,Math.min(take,nottake));
        return dp.get(ind).get(sum);
    }

    public int tab(int[] arr, int n,int total){
        ArrayList<ArrayList<Integer>> dp=new ArrayList<>();
        for(int i=0;i<=n;i++){
            dp.add(new ArrayList<>(Collections.nCopies(total+1,0)));
        }
        for(int i=0;i<=total;i++){
            dp.get(0).set(i,Math.abs(total-2*i));
        }
        for(int i=1;i<=n;i++){
            for(int j=0;j<=total;j++){
                int nottake=dp.get(i-1).get(j);
                int take=Integer.MAX_VALUE;
                if(j+arr[i-1]<=total){
                    take=dp.get(i-1).get(j+arr[i-1]);
                }
                dp.get(i).set(j,Math.min(take,nottake));
            }
        }
        return dp.get(n).get(0);
    }

    public int space(int[] arr, int n,int total){
        ArrayList<Integer> prev=new ArrayList<>(Collections.nCopies(total+1,0));
        for(int i=0;i<=total;i++){
            prev.set(i,Math.abs(total-2*i));
        }
        for(int i=1;i<=n;i++){
            ArrayList<Integer> cur=new ArrayList<>(Collections.nCopies(total+1,0));
            for(int j=0;j<=total;j++){
                int nottake=prev.get(j);
                int take=Integer.MAX_VALUE;
                if(j+arr[i-1]<=total){
                    take=prev.get(j+arr[i-1]);
                }
                cur.set(j,Math.min(take,nottake));
            }
            prev=cur;
        }
        return prev.get(0);
    }
}