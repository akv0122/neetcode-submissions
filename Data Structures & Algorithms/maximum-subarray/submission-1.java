class Solution {
    public int maxSubArray(int[] nums) {
        int maxSum = nums[0];
        int currSum = nums[0];

        for (int i = 1; i < nums.length; i++) {
            currSum = Math.max(nums[i], currSum + nums[i]); //either start new subarray or get the max by adding element to it
            maxSum = Math.max(maxSum, currSum); //get the actual max of each subarray sum we encounter
        }

        return maxSum;
    }
}
