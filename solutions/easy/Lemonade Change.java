// Title: Lemonade Change
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/lemonade-change/

            if (b == 5) {
                five++;
        for (int b: bills) {
    public boolean lemonadeChange(int[] bills) {
        int five = 0, ten = 0;
            } else if (b == 10) {
                if (five <= 0) {
                    return false;
                } else {
                    five--;
                    ten++;
                }
            } else {
                if ((five > 0 && ten > 0) || five >= 3)
                    if (five > 0 && ten > 0) {
                        five--;
                        ten--;
                    } else
                        five -= 3;
