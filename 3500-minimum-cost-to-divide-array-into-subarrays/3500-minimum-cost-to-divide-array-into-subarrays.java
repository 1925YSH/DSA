
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        // Calculate prefix sums
        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        long totalCost = prefixCost[n];

        long[] dp = new long[n + 1];

        java.util.Arrays.fill(dp, Long.MAX_VALUE);
        dp[0] = 0;

        // DP: minimum cost to divide the first i elements
        for (int i = 1; i <= n; i++) {

            for (int j = 0; j < i; j++) {

                long segmentCost =
                    prefixNums[i] * (prefixCost[i] - prefixCost[j]);

                long cutCost = 0;

                if (j > 0) {
                    cutCost = (long) k * (totalCost - prefixCost[j]);
                }

                long current = dp[j] + segmentCost + cutCost;

                dp[i] = Math.min(dp[i], current);
            }
        }

        return dp[n] + (long) k * totalCost;
    }
}
