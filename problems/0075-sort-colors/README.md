# 75. Sort Colors

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Single-pass three-way partitioning (Dutch National Flag algorithm)
- **Problem Link:** https://leetcode.com/problems/sort-colors/
- **Submission:** [#2229258135](https://leetcode.com/problems/sort-colors/submissions/2229258135/) — Accepted (`90 / 90 testcases passed`)
- **Solved At:** Jan 01, 2027 11:50
- **Runtime:** 0 ms (Beats 100.00%)
- **Memory:** 43.48 MB (Beats 8.83%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public void sortColors(int[] a) {
        int b = 0;
        int c = 0;
        int d = a.length - 1;
        while (c <= d) {
            if (a[c] == 0) {
                int e = a[b];
                a[b] = a[c];
                a[c] = e;
                b++;
                c++;
            } else if (a[c] == 1) {
                c++;
            } else {
                int e = a[c];
                a[c] = a[d];
                a[d] = e;
                d--;
            }
        }
    }
}
```

## Explanation

### Approach: Dutch National Flag (Three-Pointer Partition)

Maintain three regions: indices `[0, b - 1]` contain `0`s, `[b, c - 1]` contain `1`s, `[c, d]` are unexplored, and `[d + 1, n - 1]` contain `2`s. If `a[c] == 0`, swap with `b` and advance both `b` and `c`. If `a[c] == 1`, simply advance `c`. If `a[c] == 2`, swap with `d` and decrement `d` without advancing `c` because the swapped-in element is unexamined.

### Variable Mapping

| Variable | Meaning |
| --- | --- |
| `a` | Input array of `0`s, `1`s, and `2`s sorted in place |
| `b` | Next position for a `0` (low pointer) |
| `c` | Current element index (mid pointer) |
| `d` | Next position for a `2` (high pointer) |
| `e` | Temporary swap variable |

### Step-by-Step Walkthrough

For `a = [2,0,2,1,1,0]`:

- Start: `b = 0, c = 0, d = 5`.
- `a[0] = 2`: swap with `a[5]` -> `[0,0,2,1,1,2]`, `d = 4`.
- `a[0] = 0`: swap with `a[0]`, `b = 1, c = 1`.
- `a[1] = 0`: swap with `a[1]`, `b = 2, c = 2`.
- `a[2] = 2`: swap with `a[4]` -> `[0,0,1,1,2,2]`, `d = 3`.
- `a[2] = 1`: `c = 3`; `a[3] = 1`: `c = 4` (`c > d`, stop).
- Result: `[0,0,1,1,2,2]`.

### Edge Cases

- Single element array: loop runs once and preserves the element.
- Already sorted or all identical values: completes in one linear pass without disturbing order.

### Complexity Analysis

- **Time Complexity:** $O(n)$ — every iteration either advances `c` or decrements `d`.
- **Space Complexity:** $O(1)$ — constant extra pointer variables.
