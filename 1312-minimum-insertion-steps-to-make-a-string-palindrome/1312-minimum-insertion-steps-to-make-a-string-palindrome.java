class Solution {
    public int minInsertions(String s) {
        String s1=s;
        String s2=rev(s);
        int lps=space(s1,s2);
        return s.length()-lps;
    }
    public int space(String str1, String str2){
        int m=str1.length();
        int n=str2.length();
        ArrayList<Integer> prev=new ArrayList<>(Collections.nCopies(n+1,0));
        for(int j=0;j<=n;j++){
            prev.set(j,0);
        }
        for(int i=1;i<=m;i++){
            ArrayList<Integer> cur=new ArrayList<>(Collections.nCopies(n+1,0));
            for(int j=1;j<=n;j++){
                if(str1.charAt(i-1)==str2.charAt(j-1)){
                    cur.set(j,1+prev.get(j-1)); 
                }else{
                    cur.set(j,Math.max(prev.get(j),cur.get(j-1)));
                }
            }
            prev=cur;
        }
        return prev.get(n);
    }

    public String rev(String s){
        String k="";
        for(int i=s.length()-1;i>=0;i--){
            char p=s.charAt(i);
            k+=p;
        }
        return k;
    }
}