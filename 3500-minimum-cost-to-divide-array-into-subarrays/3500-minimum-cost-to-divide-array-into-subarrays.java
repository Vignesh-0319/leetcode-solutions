class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNums = new long[n + 1];
        long[] prefCost = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefNums[i + 1] = prefNums[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }
        long[] dp = new long[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            dp[i] = Long.MAX_VALUE;
            for (int j = i; j < n; j++) {
                long segCost = prefCost[j + 1] - prefCost[i];
                long first = (prefNums[j + 1] + k) * segCost;
                long rest = dp[j + 1] + (long) k * (prefCost[n] - prefCost[j + 1]);
                dp[i] = Math.min(dp[i], first + rest);
            }
        }
        return dp[0];
    }
}