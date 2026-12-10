class Solution {
    public boolean canPartition(int[] arr) {
        int n=arr.length;
        int sum=0;
        for(int i=0;i<n;i++){
            sum+=arr[i];
        }
        int target=sum/2;
        if(sum%2!=0) return false;
        ArrayList<ArrayList<Boolean>> dp=new ArrayList<>();
        for(int i=0;i<n;i++){
            dp.add(new ArrayList<>(Collections.nCopies(target+1,false)));
        }
        // return func(n,arr,n-1,target);
        // return mem(n,arr,n-1,target,dp);
        // return tab(n,arr,target);
        return space(n,arr,target);
    }

    public boolean func(int n, int[] arr,int ind,int target){
        if(target==0) return true;
        if(ind==0) return (arr[0]==target);
        boolean nottake=func(n,arr,ind-1,target);
        boolean take=false;
        if(target>=arr[ind]) take=func(n,arr,ind-1,target-arr[ind]);
        return take|nottake;
    }

    public boolean mem(int n, int[] arr,int ind,int target,ArrayList<ArrayList<Boolean>> dp){
        if(target==0) return true;
        if(ind==0) return (arr[0]==target);
        if(dp.get(ind).get(target)!=false) return dp.get(ind).get(target);
        boolean nottake=func(n,arr,ind-1,target);
        boolean take=false;
        if(target>=arr[ind]) take=func(n,arr,ind-1,target-arr[ind]);
        dp.get(ind).set(target,take|nottake);
        return dp.get(ind).get(target);
    }

    public boolean tab(int n, int[] arr,int target){
        ArrayList<ArrayList<Boolean>> dp=new ArrayList<>();
        for(int i=0;i<n;i++){
            dp.add(new ArrayList<>(Collections.nCopies(target+1,false)));
        }
        for(int i=0;i<n;i++){
            dp.get(i).set(0,true);
        }
        dp.get(0).set(arr[0],true);
        for(int ind=1;ind<n;ind++){
            for(int j=1;j<=target;j++){
                boolean nottake=dp.get(ind-1).get(j);
                boolean take=false;
                if(j>=arr[ind]) take=dp.get(ind-1).get(j-arr[ind]);
                dp.get(ind).set(j,take|nottake);
            }
        }
        return dp.get(n-1).get(target);
    }

    public boolean space(int n, int[] arr,int target){
        ArrayList<Boolean> prev=new ArrayList<>(Collections.nCopies(target+1,false));
        prev.set(0,true);
        if(arr[0]<=target){
            prev.set(arr[0],true);
        }
        for(int i=1;i<n;i++){
            ArrayList<Boolean> cur=new ArrayList<>(Collections.nCopies(target+1,false));
            cur.set(0,true);
            for(int j=1;j<=target;j++){
                boolean nottake=prev.get(j);
                boolean take=false;
                if(j>=arr[i]) take=prev.get(j-arr[i]);
                cur.set(j,take|nottake);
            }
            prev=cur;
        }
        return prev.get(target);
    }
}