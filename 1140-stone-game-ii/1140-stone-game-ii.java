
class Solution {
    public int stoneGameII(int[] piles) {
        int n = piles.length;

        // Suffix sum: total stones from index i to end
        int[] suffix = new int[n + 1];

        for (int i = n - 1; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + piles[i];
        }

        int[][] dp = new int[n][n + 1];

        return solve(0, 1, piles, suffix, dp);
    }

    private int solve(int i, int M, int[] piles,
                      int[] suffix, int[][] dp) {

        int n = piles.length;

        // All remaining piles can be taken.
        if (i + 2 * M >= n) {
            return suffix[i];
        }

        if (dp[i][M] != 0) {
            return dp[i][M];
        }

        int best = 0;

        // Try taking X piles.
        for (int X = 1; X <= 2 * M; X++) {

            // Current player takes X piles.
            // Opponent then plays optimally.
            int opponent = solve(
                i + X,
                Math.max(M, X),
                piles,
                suffix,
                dp
            );

            // Total remaining stones - opponent's stones
            int current = suffix[i] - opponent;

            best = Math.max(best, current);
        }

        dp[i][M] = best;
        return best;
    }
}
