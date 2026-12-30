// Title: Kth Distinct String in an Array
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/kth-distinct-string-in-an-array/

        for (String v : arr) {
            if (counter.get(v) == 1) {
                --k;
                if (k == 0) {
                    return v;
                }
            }
        }
        return "";
    }
}
        }
            counter.put(v, counter.getOrDefault(v, 0) + 1);
        Map<String, Integer> counter = new HashMap<>();
        for (String v : arr) {
class Solution {
    public String kthDistinct(String[] arr, int k) {
