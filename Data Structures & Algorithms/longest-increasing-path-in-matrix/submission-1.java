class Solution {
    int[][] directions = {{1, 0}, {0, 1}, {-1, 0}, {0, -1}};
    int[][] dp;

    public int longestIncreasingPath(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;

        dp = new int[m][n]; // stores longest strictly increaing path starting from cell i, j

        int result = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                result = Math.max(result, dfs(matrix, i, j));
            }
        }

        return result;
    }

    private int dfs(int[][] matrix, int i, int j){

        if(dp[i][j] != 0) return dp[i][j]; //not calculate again if already calculated

        int maxLength = 1; //every elemenet itself forms an increasing path of length 1

        for(int[] dir : directions){
            int newRow = i + dir[0]; 
            int newCol = j + dir[1]; 

            //check boundaries
            if( newRow < 0 || newCol < 0 || newRow >= matrix.length || newCol >=matrix[0].length) 
                continue; 

            if(matrix[newRow][newCol] > matrix[i][j]){ //valid case
                int pathLength = 1 + dfs(matrix, newRow, newCol); 
                maxLength = Math.max(maxLength, pathLength); 

            }

        }

        dp[i][j] = maxLength; 

        return maxLength; 


    }
}
