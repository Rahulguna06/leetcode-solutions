# 26. Remove Duplicates from Sorted Array

- **Difficulty:** Easy
- **Language:** Java
- **Approach:** Two-pointer in-place overwrite
- **Problem Link:** https://leetcode.com/problems/remove-duplicates-from-sorted-array/
- **Submission:** [#2223004728](https://leetcode.com/problems/remove-duplicates-from-sorted-array/submissions/2223004728/) — Accepted (`362 / 362 testcases passed`)
- **Solved At:** Dec 23, 2026 09:55 IST (`2026-12-23T04:25:55Z`)
- **Runtime:** 1 ms (Beats 99.70%)
- **Memory:** 46.34 MB (Beats 21.77%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public int removeDuplicates(int[] a) {
        if (a.length == 0) {
            return 0;
        }
        int b = 1;
        for (int c = 1; c < a.length; c++) {
            if (a[c] != a[c - 1]) {
                a[b++] = a[c];
            }
        }
        return b;
    }
}
```

## Explanation

### Approach: Two-Pointer In-Place Overwrite
Because the input array `a` is already sorted in non-decreasing order, all duplicate values appear consecutively. Maintain a slow write pointer `b` marking the next slot for a unique element and a fast read pointer `c` scanning from index `1`. Whenever `a[c]` differs from `a[c - 1]`, write it to `a[b++]`.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Input sorted integer array (`nums`) |
| `b` | Slow write index / count of unique elements placed so far |
| `c` | Fast read index scanning `a` from `1` to `a.length - 1` |

### Step-by-Step Walkthrough
1. Return `0` immediately if `a.length == 0`.
2. Initialize `b = 1` because `a[0]` is always the first unique element.
3. For `c` from `1` to `a.length - 1`:
   - If `a[c] != a[c - 1]`, copy `a[b++] = a[c]`.
4. Return `b`, which equals the length of the deduplicated prefix `a[0..b-1]`.

### Edge Cases
- **Empty array:** explicitly guarded by `if (a.length == 0) return 0`.
- **Single element array:** loop does not execute; returns `1`.
- **All identical elements:** `a[c] != a[c - 1]` is never true; returns `1` with `a[0]` preserved.

### Complexity Analysis
- **Time Complexity:** $O(n)$ — single linear scan of `a`.
- **Space Complexity:** $O(1)$ — modifies `a` in place using only integer pointers.
