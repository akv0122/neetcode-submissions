class Solution {
    public boolean canJump(int[] nums) {
        int maxReach = 0;//max jump index

        for (int i = 0; i < nums.length; i++) {
            if (i > maxReach)
                return false;

            maxReach = Math.max(maxReach, i + nums[i]);

            if (maxReach >= nums.length - 1)
                return true; // last index check
        }

        return false; 
    }
}
