// Title: Jump Game
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/jump-game/

            if (nums[i] == 0) {
                boolean check = false;
                for (int j = 0; j < i; j++) {
                    if (i - j - nums[j] < 0) {
        for (int i = 0; i < nums.length; i++) {
    public boolean canJump(int[] nums) {
class Solution {
                        check = true;
                        break;
                    }
                }
                if (!check && i != nums.length - 1)
                    return false;
            }
        }
        return true;
    }
}
