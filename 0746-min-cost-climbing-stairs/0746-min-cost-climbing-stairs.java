class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n=cost.length;
        int[] dp=new int[n];
        dp[n-1]=cost[n-1];
        dp[n-2]=cost[n-2];
        for(int i=n-3;i>=0;i--)
        {
            dp[i]=cost[i]+Math.min(dp[i+1],dp[i+2]);
        }
        return Math.min(dp[0],dp[1]);
    }
}
    // static int[] dp;
    // public int minCostClimbingStairs(int[] cost) {
    //     int n=cost.length;
    //     dp=new int[n];
    //     Arrays.fill(dp,-1);
    //     return Math.min(mincost(0,cost),mincost(1,cost));
    // }
    // private int mincost(int i,int[] cost)
    // {
    //     if(i>=cost.length)
    //     return 0;
    //     if(dp[i]!=-1)
    //     return dp[i];
    //     return dp[i]=cost[i]+Math.min(mincost(i+1,cost),mincost(i+2,cost));
    // }
