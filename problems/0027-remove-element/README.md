# 27. Remove Element

- **Difficulty:** Easy
- **Language:** Java
- **Approach:** Two-pointer in-place filtering
- **Problem Link:** https://leetcode.com/problems/remove-element/
- **Submission:** [#2223004979](https://leetcode.com/problems/remove-element/submissions/2223004979/) — Accepted (`116 / 116 testcases passed`)
- **Solved At:** Dec 23, 2026 09:56 IST (`2026-12-23T04:26:21Z`)
- **Runtime:** 0 ms (Beats 100.00%)
- **Memory:** 43.04 MB (Beats 35.59%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public int removeElement(int[] a, int b) {
        int c = 0;
        for (int d = 0; d < a.length; d++) {
            if (a[d] != b) {
                a[c++] = a[d];
            }
        }
        return c;
    }
}
```

## Explanation

### Approach: Two-Pointer In-Place Filtering
Keep a slow write index `c` representing the next position for a kept element, and iterate a fast read index `d` across the entire array. Whenever `a[d] != b`, overwrite `a[c++]` with `a[d]`, preserving the relative order of all remaining elements.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Input integer array (`nums`) |
| `b` | Target value to remove (`val`) |
| `c` | Slow write index / count of retained elements |
| `d` | Fast read index traversing `a` |

### Step-by-Step Walkthrough
1. Initialize `c = 0`.
2. For `d` from `0` to `a.length - 1`:
   - If `a[d] != b`, assign `a[c++] = a[d]`.
3. Return `c`, the number of elements in `a[0..c-1]` not equal to `b`.

### Edge Cases
- **Empty array (`a.length == 0`):** loop skips and returns `0`.
- **All elements equal `b`:** nothing is written; returns `0`.
- **No elements equal `b`:** every element stays in place and returns `a.length`.

### Complexity Analysis
- **Time Complexity:** $O(n)$ — single linear pass over `a`.
- **Space Complexity:** $O(1)$ — filters in place using only two integer indices.
