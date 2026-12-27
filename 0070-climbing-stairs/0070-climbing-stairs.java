class Solution {
    static int[] dp;
    public int climbStairs(int n) {
        dp=new int[n];
        Arrays.fill(dp,-1);
        return distinctWays(0,n);
    }
    public int distinctWays(int i,int n)
    {
        if(i>n)
        return 0;
        if(i==n)
        return 1;
        if(dp[i]!=-1)
        return dp[i];
        return dp[i]=distinctWays(i+1,n)+distinctWays(i+2,n);
    }
}