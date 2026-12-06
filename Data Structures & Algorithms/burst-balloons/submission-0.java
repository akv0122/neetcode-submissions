class Solution {
    public int maxCoins(int[] nums) {
        int n = nums.length;

        int[] arr = new int[n + 2];
        arr[0] = 1;
        arr[n + 1] = 1; // assume the out of bounds value is 1.

        for (int i = 0; i < n; i++) { // copying elements to the arr
            arr[i + 1] = nums[i];
        }

        int[][] dp = new int[n + 2][n + 2];
        // repersents max coins we can collect by bursting balloons from i to j

        for (int len = 1; len <= n; len++) {
            for (int i = 1; i <= n - len + 1; i++) {
                int j = i + len - 1;

                for (int k = i; k <= j; k++) {
                    int coins = arr[i - 1] * arr[k] * arr[j + 1];
                    int left = dp[i][k - 1];
                    int right = dp[k + 1][j];
                    int totalCoins = coins + left + right;
                    dp[i][j] = Math.max(dp[i][j], totalCoins);
                }
            }
        }

        return dp[1][n];
    }
}
