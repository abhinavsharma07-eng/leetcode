// Title: Largest Positive Integer That Exists With Its Negative
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/largest-positive-integer-that-exists-with-its-negative/

        for (int n : nums) {
            set.add(n);
            if (set.contains(-n))
                max = Math.max(max, Math.abs(n));
        }
        return max;
    }
