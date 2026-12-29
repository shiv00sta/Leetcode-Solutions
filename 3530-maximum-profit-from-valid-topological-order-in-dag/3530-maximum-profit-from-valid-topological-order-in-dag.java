
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int size = 1 << n;

        // Store prerequisites for each node
        int[] need = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            need[v] |= (1 << u);
        }

        // DP array
        long[] dp = new long[size];

        java.util.Arrays.fill(dp, -1);

        dp[0] = 0;

        // Iterate through all possible masks
        for (int mask = 0; mask < size; mask++) {

            if (dp[mask] == -1) {
                continue;
            }

            // Current position (1-based)
            int pos = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {

                // Skip already processed nodes
                if ((mask & (1 << i)) != 0) {
                    continue;
                }

                // Check whether all prerequisites are completed
                if ((mask & need[i]) == need[i]) {

                    int newMask = mask | (1 << i);

                    long profit = dp[mask] + (long) score[i] * pos;

                    dp[newMask] = Math.max(dp[newMask], profit);
                }
            }
        }

        return (int) dp[size - 1];
    }
}
