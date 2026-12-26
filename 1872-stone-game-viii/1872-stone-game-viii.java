class Solution {
    public int stoneGameVIII(int[] stones) {
        int n = stones.length;

        // Calculate prefix sum
        int[] prefix = new int[n];

        prefix[0] = stones[0];

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + stones[i];
        }

        // Initial answer: take all stones
        int dp = prefix[n - 1];

        // Process from right to left
        for (int i = n - 2; i >= 1; i--) {
            dp = Math.max(dp, prefix[i] - dp);
        }

        return dp;
    }
}