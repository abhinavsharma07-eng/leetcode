// Title: Count Negative Numbers in a Sorted Matrix
            // Difficulty: Easy
            // Language: C
            // Link: https://leetcode.com/problems/count-negative-numbers-in-a-sorted-matrix/

        if (arr[mid] < 0)
            hi = mid;
        else
            lo = mid + 1;
    }
    return n - lo;
}
int countNegatives(int** grid, int gridSize, int* gridColSize) {
    int sum = 0;
    for (int i = 0; i < gridSize; i++) {
        sum += count(grid[i], gridColSize[i]);
    }
    return sum;
}
        int mid = (hi - lo) / 2 + lo;
    while (lo < hi) {
    int hi = n;
    int lo = 0;
int count(int* arr, int n) {
