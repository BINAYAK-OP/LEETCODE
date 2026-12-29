
class Solution {
    int[][] dp;

    public int uniquePaths(int m, int n) {
        dp = new int[m+1][n+1];
        return paths(m,n);
    }

    public int paths(int i, int j) {

        if (i == 1 || j == 1) {
            return 1;
        }

        if(dp[i][j]!=0)
        return dp[i][j];

        return dp[i][j] = paths(i-1,j)+paths(i,j-1);
    }
}