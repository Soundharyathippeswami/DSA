
class Solution {
    public boolean canCross(int[] stones) {

        int n = stones.length;

        // First jump must be 1
        if (stones[1] != 1) {
            return false;
        }

        // dp[i][k] means:
        // Can we reach stone i with previous jump k?
        boolean[][] dp = new boolean[n][n + 1];

        // Starting position
        dp[0][0] = true;

        for (int i = 1; i < n; i++) {

            for (int j = 0; j < i; j++) {

                // Distance between two stones
                int jump = stones[i] - stones[j];

                // A jump cannot be greater than n
                if (jump > n) {
                    continue;
                }

                // Check previous jump possibilities
                if (dp[j][jump - 1] ||
                    dp[j][jump] ||
                    (jump + 1 <= n && dp[j][jump + 1])) {

                    dp[i][jump] = true;
                }
            }
        }

        // Check whether last stone is reachable
        for (int k = 0; k <= n; k++) {
            if (dp[n - 1][k]) {
                return true;
            }
        }

        return false;
    }
}
