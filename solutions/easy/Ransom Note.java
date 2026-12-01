// Title: Ransom Note
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/ransom-note/

    int x = 97;
class Solution {

    public boolean canConstruct(String ransomNote, String magazine) {
        int[] letter = new int[26];
        for (int i = 0; i < magazine.length(); i++)
            letter[(int) magazine.charAt(i) - x]++;
        for (int i = 0; i < ransomNote.length(); i++)
            if (letter[(int) ransomNote.charAt(i) - x] == 0)
                return false;
            else
                letter[(int) ransomNote.charAt(i) - x]--;
        return true;
    }
}
