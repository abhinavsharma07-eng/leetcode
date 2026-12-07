// Title: Number of Distinct Averages
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/number-of-distinct-averages/

class Solution {
    public int distinctAverages(int[] nums) {
        Arrays.sort(nums);
        int i = 0, j = nums.length - 1;
        while (i < j) {
            int sum = nums[i] + nums[j];
        }
    }
        HashSet<Integer> set = new HashSet<>();
            set.add(sum);
        return set.size();
            i++;
            j--;
}
