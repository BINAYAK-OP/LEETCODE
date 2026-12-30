class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m=obstacleGrid.length;
        int n=obstacleGrid[0].length;
        int[][] dp=new int[m][n];
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                  if(obstacleGrid[i][j]==1)
                dp[i][j]=0;
                else if(i==0 && j==0)
                dp[i][j]=1;
                else if(i==0 && j>0)
                dp[0][j]=dp[0][j-1];
                 else if(j==0 && i>0)
                dp[i][0]=dp[i-1][0];
                else
                dp[i][j]=dp[i-1][j]+dp[i][j-1];
            }
        }
        return dp[m-1][n-1];
    }
}
    // int[][] dp;

    // public int uniquePathsWithObstacles(int[][] obstacleGrid) {
    //     int m=obstacleGrid.length;
    //     int n=obstacleGrid[0].length;
    //     dp = new int[m][n];
    //     for(int i = 0; i < m; i++) {  // you can also leave this part as you 
    //      Arrays.fill(dp[i], -1); //can solve it without filling -1;
    //      }
    //      return paths(m-1,n-1,obstacleGrid);
     
    // }
    // public int paths(int i, int j,int[][] arr) {
    //     if(i < 0 || j < 0)
    //         return 0;

    //     if(arr[i][j]==1)
    //     return 0;

    //     if (i == 0 && j == 0) {
    //         return 1;
    //     }

    //     if(dp[i][j]!=-1)
    //     return dp[i][j];

    //     return dp[i][j] = paths(i-1,j,arr)+paths(i,j-1,arr);
    // }
