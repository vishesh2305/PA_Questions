// 139. Word Break
// https://leetcode.com/problems/word-break/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-12-11 17:15:29
// Runtime:    9 ms (beats 46.56%)
// Memory:     45.6 MB (beats 44.48%)
// Topics:     Array, Hash Table, String, Dynamic Programming, Trie, Memoization, Brute-Force Search

class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        int n = s.length();

        Set<String> wordSet = new HashSet<>(wordDict);
        
        boolean[] dp = new boolean[n+1];

        dp[0] = true;

        for(int i=1; i<=n; i++){
            for(int j=0; j<i; j++){
                if(dp[j] && wordSet.contains(s.substring(j, i))){
                    dp[i] = true;
                    break;
                }
            }
        }

        return dp[n];

    }
}
