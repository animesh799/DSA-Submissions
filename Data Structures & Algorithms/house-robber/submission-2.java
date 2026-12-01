class Solution {
    public int rob(int[] nums) {
        int dp[]=new int[nums.length];

        for(int i=0;i<nums.length;i++){
            dp[i]=-1;
        }

        return maxAmount(0,nums.length,nums,dp);
        
    }

    private int maxAmount(int idx,int len,int[] nums,int[] dp){
        if(idx>=len) return 0;

        if(dp[idx]!=-1) return dp[idx];

        dp[idx]=Math.max((nums[idx]+maxAmount(idx+2,len,nums,dp)),maxAmount(idx+1,len,nums,dp));

        return dp[idx];
    }
}
