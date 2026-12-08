class Solution {
    public boolean isMatch(String s, String p) {
        Boolean[][] dp = new Boolean[s.length() + 1][p.length()+1];
        return isMatch(s, p, 0, 0, dp);
    }

    private boolean isMatch(String s, String p, int sIndex, int pIndex, Boolean[][] dp) {
        // base condition
        if (sIndex == s.length() && pIndex == p.length()) {
            return true;
        }

        if(pIndex >= p.length()) return false; 

        if(dp[sIndex][pIndex] != null) return dp[sIndex][pIndex]; 
        

        boolean charsMatch = sIndex < s.length() && (s.charAt(sIndex) == p.charAt(pIndex) || p.charAt(pIndex) == '.');
        boolean nextOneStar = pIndex + 1 < p.length() && p.charAt(pIndex + 1) == '*';

        final boolean isMatch;

        if (charsMatch) {
            if (nextOneStar) {
                isMatch = isMatch(s, p, sIndex, pIndex + 2, dp) || //use zero occurences
                    isMatch(s, p, sIndex + 1, pIndex, dp); //use one or more occurences

            } else {
                isMatch = isMatch(s, p, sIndex + 1, pIndex + 1, dp);
            }

        } else { // chars dont match

            if (nextOneStar) {
                isMatch = isMatch(s, p, sIndex, pIndex + 2, dp);

            } else {
                isMatch = false;
            }
        }

        dp[sIndex][pIndex] = isMatch;

        return isMatch; 
    }
}
