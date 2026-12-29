import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int[] pre = new int[n];

        for (int[] e : edges) {
            pre[e[1]] |= (1 << e[0]);
        }

        int[] dp = new int[1 << n];
        Arrays.fill(dp, Integer.MIN_VALUE);

        dp[0] = 0;

        for (int mask = 0; mask < (1 << n); mask++) {

            if (dp[mask] == Integer.MIN_VALUE) {
                continue;
            }

            int pos = Integer.bitCount(mask) + 1;

            for (int v = 0; v < n; v++) {

                if ((mask & (1 << v)) != 0) {
                    continue;
                }

                if ((mask & pre[v]) != pre[v]) {
                    continue;
                }

                int newMask = mask | (1 << v);

                dp[newMask] = Math.max(
                    dp[newMask],
                    dp[mask] + pos * score[v]
                );
            }
        }

        return dp[(1 << n) - 1];
    }
}