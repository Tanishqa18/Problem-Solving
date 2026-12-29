class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int[] prerequisites = new int[n];

        for (int[] edge : edges) {
            prerequisites[edge[1]] |= (1 << edge[0]);
        }

        int total = 1 << n;

        long[] dp = new long[total];

        java.util.Arrays.fill(dp, Long.MIN_VALUE);

        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == Long.MIN_VALUE) {
                continue;
            }

            int position = Integer.bitCount(mask) + 1;

            for (int node = 0; node < n; node++) {

                int bit = 1 << node;

                if ((mask & bit) == 0 &&
                    (prerequisites[node] & mask) == prerequisites[node]) {

                    int newMask = mask | bit;

                    long profit = dp[mask] + (long) score[node] * position;

                    dp[newMask] = Math.max(dp[newMask], profit);
                }
            }
        }

        return (int) dp[total - 1];
    }
}
