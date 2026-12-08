// 879. Profitable Schemes
// https://leetcode.com/problems/profitable-schemes/
// Difficulty: Hard
// Language:   Java
// Submitted:  2026-12-08 19:43:16
// Runtime:    41 ms (beats 49.21%)
// Memory:     59.2 MB (beats 56.35%)
// Topics:     Array, Dynamic Programming, Knapsack Problem, 0-1 Knapsack

class Solution {
    public int profitableSchemes(int n, int minProfit, int[] group, int[] profit) {
        int MOD = 1_000_000_007;
        int m = group.length;
        int[][][] dp = new int[m+1][n+1][minProfit+1];

        for(int j=0; j<=n; j++){
            dp[0][j][0] = 1;
        }

        for(int i=1; i<=m; i++){
            int p = group[i-1];
            int e = profit[i-1];
            for(int j=0; j<=n; j++){
                for(int k=0; k<=minProfit; k++){
                    dp[i][j][k] = dp[i-1][j][k];
                    if(j >= p){
                        int pProfit = Math.max(0, k-e);
                        dp[i][j][k] = (dp[i][j][k] + dp[i-1][j-p][pProfit]) % MOD;
                    }
                }
            }
        }

        return dp[m][n][minProfit];

    }
}
