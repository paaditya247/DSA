
class Solution {
    public boolean predictTheWinner(int[] nums) {

        int n = nums.length;

        int[][] dp = new int[n][n];

        // Base case: Only one element
        for (int i = 0; i < n; i++) {
            dp[i][i] = nums[i];
        }

        // Calculate for larger subarrays
        for (int len = 2; len <= n; len++) {

            for (int i = 0; i <= n - len; i++) {

                int j = i + len - 1;

                int left = nums[i] - dp[i + 1][j];

                int right = nums[j] - dp[i][j - 1];

                dp[i][j] = Math.max(left, right);
            }
        }

        return dp[0][n - 1] >= 0;
    }
}
