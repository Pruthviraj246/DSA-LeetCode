class Solution {
    public int maxScore(int[] nums, int k) {
        int n=nums.length;
        int leftSum=0;
        int rightSum=0;
        int max=0;
        for(int i=0;i<k;i++){
            leftSum+=nums[i];
            max=leftSum;
        }
        int r=n-1;
        for(int i=k-1;i>=0;i--){
            leftSum-=nums[i];
            rightSum+=nums[r];
            r--;
            max=Math.max(max,leftSum+rightSum);
        }
        return max;
    }
}