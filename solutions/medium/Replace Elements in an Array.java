// Title: Replace Elements in an Array
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/replace-elements-in-an-array/

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> set = new HashMap<>();

        for (int i = 0; i < nums.length; i++)
            set.put(nums[i], i);

        for (int i = 0; i < operations.length; i++) {
            int index = set.get(operations[i][0]);
            nums[index] = operations[i][1];
            set.put(nums[index], index);
        }
        return nums;
    }
}
