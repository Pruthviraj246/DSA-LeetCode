class Solution {
    public String shortestCommonSupersequence(String str1, String str2) {
        int m=str1.length();
        int n=str2.length();
        ArrayList<ArrayList<Integer>> dp=new ArrayList<>();
        for(int i=0;i<=m;i++){
            dp.add(new ArrayList<>(Collections.nCopies(n+1,0)));
        }
        for(int i=0;i<=m;i++){
            dp.get(i).set(0,0);
        }
        for(int j=0;j<=n;j++){
            dp.get(0).set(j,0);
        }
        for(int i=1;i<=m;i++){
            for(int j=1;j<=n;j++){
                if(str1.charAt(i-1)==str2.charAt(j-1)){
                    dp.get(i).set(j,1+dp.get(i-1).get(j-1)); 
                }else{
                    dp.get(i).set(j,Math.max(dp.get(i-1).get(j),dp.get(i).get(j-1)));
                }
            }
        }

        StringBuilder ans=new StringBuilder();
        int i=m;
        int j=n;
        while(i>0 && j>0){
            if(str1.charAt(i-1)==str2.charAt(j-1)){
                ans.append(str1.charAt(i-1));
                i--;
                j--;
            }else if(dp.get(i-1).get(j)>dp.get(i).get(j-1)){
                ans.append(str1.charAt(i-1));
                i--;
            }else{
                ans.append(str2.charAt(j-1));
                j--;
            }
        }
        while(i>0){
            ans.append(str1.charAt(i-1));
            i--;
        }
        while(j>0){
            ans.append(str2.charAt(j-1));
            j--;
        } 
        String rev=ans.reverse().toString();
        return rev;    
    }

}