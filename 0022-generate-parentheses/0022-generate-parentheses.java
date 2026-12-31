class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> ans=new ArrayList<>();
        String s="";
        func(n,s,0,0,ans);
        return ans;
    }

    public void func(int n,String s,int open,int close,List<String> ans){
        if(s.length()==2*n){
            ans.add(s);
            return;
        }
        if(open<n){
            func(n,s+"(",open+1,close,ans);
        }
        if(close<open){
            func(n,s+")",open,close+1,ans);
        }
    }
}