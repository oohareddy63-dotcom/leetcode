class Solution {

    public int calculateMinimumHP(int[][] dungeon) {

        int m = dungeon.length;
        int n = dungeon[0].length;

        int[][] dp = new int[m][n];

        // Destination cell
        dp[m - 1][n - 1] =
                Math.max(1, 1 - dungeon[m - 1][n - 1]);

        // Last row
        for (int j = n - 2; j >= 0; j--) {

            dp[m - 1][j] =
                    Math.max(1,
                        dp[m - 1][j + 1] - dungeon[m - 1][j]);
        }

        // Last column
        for (int i = m - 2; i >= 0; i--) {

            dp[i][n - 1] =
                    Math.max(1,
                        dp[i + 1][n - 1] - dungeon[i][n - 1]);
        }

        // Remaining cells
        for (int i = m - 2; i >= 0; i--) {

            for (int j = n - 2; j >= 0; j--) {

                int right = dp[i][j + 1];
                int down = dp[i + 1][j];

                int needed = Math.min(right, down);

                dp[i][j] =
                        Math.max(1,
                            needed - dungeon[i][j]);
            }
        }

        return dp[0][0];
    }
}