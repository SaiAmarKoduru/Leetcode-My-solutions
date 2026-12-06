
class Solution {
    public int countPathsWithXorValue(int[][] grid, int k) {
        int m = grid.length;
        int n = grid[0].length;

        int MOD = 1000000007;

        int[][][] dp = new int[m][n][16];

        
        dp[0][0][grid[0][0]] = 1;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (i == 0 && j == 0) {
                    continue;
                }

                int val = grid[i][j];

               
                if (i > 0) {
                    for (int x = 0; x < 16; x++) {
                        int newXor = x ^ val;

                        dp[i][j][newXor] =
                            (int) ((dp[i][j][newXor] 
                            + (long) dp[i - 1][j][x]) % MOD);
                    }
                }

                
                if (j > 0) {
                    for (int x = 0; x < 16; x++) {
                        int newXor = x ^ val;

                        dp[i][j][newXor] =
                            (int) ((dp[i][j][newXor] 
                            + (long) dp[i][j - 1][x]) % MOD);
                    }
                }
            }
        }

        return dp[m - 1][n - 1][k];
    }
}
