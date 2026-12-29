class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character,Integer> map=new HashMap<>();
        int max=0;
        int length=0;
        int l=0;
        int r=0;
        while(r<s.length()){
            char t=s.charAt(r);
            if(map.containsKey(t)){
                int ind=map.get(t);
                if(ind>=l){
                    l=ind+1;
                }
            }
            length=r-l+1;
            max=Math.max(length,max);
            map.put(t,r);
            r++;
        }
        return max;
    }

}