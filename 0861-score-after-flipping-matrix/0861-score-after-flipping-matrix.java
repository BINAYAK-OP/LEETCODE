
class Solution {
    public int matrixScore(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        // Step 1: Make the first column all 1s
        for (int i = 0; i < m; i++) {
            if (grid[i][0] == 0) {
                for (int j = 0; j < n; j++) {
                    grid[i][j] ^= 1;
                }
            }
        }

        // Step 2: Flip columns if zeros are greater than ones
        for (int i = 1; i < n; i++) {
            int zeros = 0, ones = 0;

            for (int j = 0; j < m; j++) {
                if (grid[j][i] == 0)
                    zeros++;
                else
                    ones++;
            }

            if (zeros > ones) {
                for (int j = 0; j < m; j++) {
                    grid[j][i] ^= 1;
                }
            }
        }

        // Step 3: Calculate the score
        int sum = 0;
        int pow = 1;

        for (int j = n - 1; j >= 0; j--) {
            int ones = 0;

            for (int i = 0; i < m; i++) {
                if (grid[i][j] == 1)
                    ones++;
            }

            sum += pow * ones;
            pow *= 2;
        }

        return sum;
    }
}
