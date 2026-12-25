// Title: Count Pairs Whose Sum is Less than Target
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/count-pairs-whose-sum-is-less-than-target/

                if (nums.get(i) + nums.get(mid) < target) {
        for (int i = 0; i < n; i++) {
            int lo = i + 1;
            int hi = n;
            while (lo < hi) {
                int mid = lo + (hi - lo) / 2;
                    lo = mid + 1;
                } else {
                    hi = mid;
                }

        int count = 0;
        int n = nums.size();
