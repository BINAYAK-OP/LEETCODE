import java.util.*;

class Solution {
    public int rob(int[] arr) {
        int n = arr.length;

        if(n == 1)
            return arr[0];

        int[] dp1 = new int[n];
        int[] dp2 = new int[n];

        Arrays.fill(dp1, -1);
        Arrays.fill(dp2, -1);

        return Math.max(
            loot(0, n-2, arr, dp1),
            loot(1, n-1, arr, dp2)
        );
    }

    private int loot(int i, int j, int[] arr, int[] dp) {
        if(i > j)
            return 0;

        if(dp[i] != -1)
            return dp[i];

        int pick = arr[i] + loot(i+2, j, arr, dp);
        int skip = loot(i+1, j, arr, dp);

        return dp[i] = Math.max(pick, skip);
    }
}