class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {
        if ((s1.length() + s2.length()) != s3.length())
            return false;

        Boolean[][] dp = new Boolean[s1.length() + 1][s2.length() + 1];

        return helper(s1, s2, s3, 0, 0, dp);
    }

    private boolean helper(String s1, String s2, String s3, int i, int j, Boolean[][] dp) {
        int n1 = s1.length();
        int n2 = s2.length();

        if (i == n1 && j == n2)
            return true;

        if (dp[i][j] != null)
            return dp[i][j];

        if (i < n1 && s1.charAt(i) == s3.charAt(i + j)) {
            boolean f1 = helper(s1, s2, s3, i + 1, j, dp);
            dp[i][j] = f1;
            if (f1)
                return true;
        }

        if (j < n2 && s2.charAt(j) == s3.charAt(i + j)) {
            boolean f2 = helper(s1, s2, s3, i, j + 1, dp);
            dp[i][j] = f2;

            if (f2)
                return true;
        }

        

        dp[i][j] = false;
        return false;
    }
}
