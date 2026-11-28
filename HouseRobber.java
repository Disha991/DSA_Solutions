class HouseRobber {
    int helper(int index,int[] nums,int[] dp){
        int n = nums.length;
        if(index>=n){
            return 0;
        }
        if(dp[index]!=-1){
            return dp[index];
        }
        int include = nums[index] + helper(index+2,nums,dp);
        int exclude = helper(index+1,nums,dp);
        dp[index] = Math.max(include,exclude);
        return dp[index];
    }
    public int rob(int[] nums) {
        int[] dp = new int[nums.length];
        Arrays.fill(dp,-1);
        return helper(0,nums,dp);
    }
}