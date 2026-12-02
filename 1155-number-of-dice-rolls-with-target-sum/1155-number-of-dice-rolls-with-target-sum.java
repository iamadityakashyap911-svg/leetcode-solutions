
class Solution {
    public int numRollsToTarget(int n, int k, int target) {
        int MOD = 1_000_000_007;

        int[] dp = new int[target + 1];
        dp[0] = 1;

        for (int dice = 1; dice <= n; dice++) {
            int[] next = new int[target + 1];

            for (int sum = 1; sum <= target; sum++) {
                for (int face = 1; face <= k && face <= sum; face++) {
                    next[sum] = (int)((next[sum] + (long)dp[sum - face]) % MOD);
                }
            }

            dp = next;
        }

        return dp[target];
    }
}
