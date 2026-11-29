class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {
        int n1 = s1.length();
        int n2 = s2.length();
        int n3 = s3.length();

        if( n1 + n2 != n3 || n1 + n2 > n3) return false; 

        boolean[][] dp = new boolean[n1 + 1][n2 + 1];

        // base fill - two empty strings can form an empty string.
        dp[0][0] = true;

        for (int i = 1; i < n1 + 1; i++) { // considering s1 and s2 is empty
            dp[i][0] = dp[i - 1][0] && s1.charAt(i - 1) == s3.charAt(i + 0 - 1);
        }

        for (int j = 1; j < n2 + 1; j++) { // considering only s2 and s1 is empty
            dp[0][j] = dp[0][j - 1] && s2.charAt(j - 1) == s3.charAt(0 + j - 1);
        }

        // fill remaining dp
        for (int i = 1; i < n1 + 1; i++) {
            for (int j = 1; j < n2 + 1; j++) {
                boolean fromS1 = dp[i - 1][j] && s1.charAt(i - 1) == s3.charAt(i + j - 1);
                boolean fromS2 = dp[i][j - 1] && s2.charAt(j - 1) == s3.charAt(i + j - 1);

                dp[i][j] = fromS1 || fromS2;
            }
        }

        return dp[n1][n2];
    }
}

//--------recursive logic

// class Solution {
//     public boolean isInterleave(String s1, String s2, String s3) {
//         if ((s1.length() + s2.length()) != s3.length())
//             return false;

//         Boolean[][] dp = new Boolean[s1.length() + 1][s2.length() + 1];

//         return helper(s1, s2, s3, 0, 0, dp);
//     }

//     private boolean helper(String s1, String s2, String s3, int i, int j, Boolean[][] dp) {
//         int n1 = s1.length();
//         int n2 = s2.length();

//         if (i == n1 && j == n2)
//             return true;

//         if (dp[i][j] != null)
//             return dp[i][j];

//         if (i < n1 && s1.charAt(i) == s3.charAt(i + j)) {
//             boolean f1 = helper(s1, s2, s3, i + 1, j, dp);
//             dp[i][j] = f1;
//             if (f1)
//                 return true;
//         }

//         if (j < n2 && s2.charAt(j) == s3.charAt(i + j)) {
//             boolean f2 = helper(s1, s2, s3, i, j + 1, dp);
//             dp[i][j] = f2;

//             if (f2)
//                 return true;
//         }

//         dp[i][j] = false;
//         return false;
//     }
// }
