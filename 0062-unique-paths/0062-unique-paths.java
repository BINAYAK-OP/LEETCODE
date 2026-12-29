
class Solution {
    public int uniquePaths(int m, int n) {
        int[][] dp=new int[m][n];
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(i==0 || j==0)
                dp[i][j]=1;
                else
                dp[i][j]=dp[i-1][j]+dp[i][j-1];
            }
        } 
        return dp[m-1][n-1];
    }
}
    // int[][] dp;

    // public int uniquePaths(int m, int n) {
    //     dp = new int[m+1][n+1];
    //     return paths(m,n);
    // }

    // public int paths(int i, int j) {

    //     if (i == 1 || j == 1) {
    //         return 1;
    //     }

    //     if(dp[i][j]!=0)
    //     return dp[i][j];

    //     return dp[i][j] = paths(i-1,j)+paths(i,j-1);
    // }
