// Title: Number of Intersecting Interval Pairs I
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/number-of-intersecting-interval-pairs-i/

class Solution {
    public int countIntersectingIntervals(int[][] intervals) {
        int inc = 0;
        for (int i = 0; i < intervals.length; i++) {
            for (int j = i + 1; j < intervals.length; j++) {
                if (Math.max(intervals[i][0], intervals[j][0]) <= Math.min
                (intervals[j][1], intervals[i][1]))
                    inc++;
            }
        }
        return inc;
    }
}
