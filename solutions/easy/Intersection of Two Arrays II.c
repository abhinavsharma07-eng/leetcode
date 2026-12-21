// Title: Intersection of Two Arrays II
            // Difficulty: Easy
            // Language: C
            // Link: https://leetcode.com/problems/intersection-of-two-arrays-ii/

        if (found[nums2[i]] > 0) {
            arr[index++] = nums2[i];
            found[nums2[i]]--;
        }
    }
    for (int i = 0; i < nums2Size; i++) {
    int* arr = malloc(1001 * sizeof(int));
    int mxlen = nums1Size > nums2Size ? nums1Size : nums2Size;
        found[nums1[i]]++;
    for (int i = 0; i < nums1Size; i++)
    int found[1001] = {0};
    int index = 0;
    *returnSize = index;
    if (index == 0) {
        free(arr);
        return NULL;
    }
    int* temp = realloc(arr, index * sizeof(int));
