class Solution {
    public int numDistinct(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (m > n)
            return 0;

        int[][] dp = new int[n + 1][m + 1];
        // ways to form first j charcates of t using firs i characters of s.

        for (int i = 0; i < n + 1;
            i++) { // exaclty one way to form an empty string i.e choose nothing.
            dp[i][0] = 1;
        }

        // we are not initializing dp[0][i] = 0; bcoz by default it is zero in java.

        for (int i = 1; i < n + 1; i++) {
            for (int j = 1; j < m + 1; j++) {
                
                //if the current chars match we have 2 choices. 
                if (s.charAt(i - 1) == t.charAt(j - 1)) {
                    // include
                    int include = dp[i - 1][j - 1];
                    // exclude
                    int exclude = dp[i - 1][j];

                    dp[i][j] = include + exclude;

                }

                else {
                    dp[i][j] = dp[i - 1][j]; // totally excluding here.
                }
            }
        }

        return dp[n][m]; 
    }
}
