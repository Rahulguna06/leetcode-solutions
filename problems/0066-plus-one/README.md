# 66. Plus One

- **Difficulty:** Easy
- **Language:** Java
- **Approach:** Reverse scan propagating carry in place with allocation only when all digits are `9`
- **Problem Link:** https://leetcode.com/problems/plus-one/
- **Submission:** [#2226690265](https://leetcode.com/problems/plus-one/submissions/2226690265/) — Accepted (`115 / 115 testcases passed`)
- **Solved At:** Dec 28, 2026 19:39
- **Runtime:** 0 ms (Beats 100.00%)
- **Memory:** 42.82 MB (Beats 56.73%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public int[] plusOne(int[] a) {
        for (int i = a.length - 1; i >= 0; i--) {
            if (a[i] < 9) {
                a[i]++;
                return a;
            }
            a[i] = 0;
        }
        int[] r = new int[a.length + 1];
        r[0] = 1;
        return r;
    }
}
```

## Explanation

### Approach: Right-to-Left Carry Propagation

Iterate from the last digit backward. The first digit strictly less than `9` is incremented and `a` is returned immediately. Any `9` encountered turns into `0` and carries forward. If the loop completes without returning, every digit was `9`, so return a new array of length `a.length + 1` with `r[0] = 1` (all other entries default to `0`).

### Variable Mapping

| Variable | Meaning |
| --- | --- |
| `a` | Input digit array (modified in place if no overflow) |
| `i` | Reverse index pointer |
| `r` | New array of length `a.length + 1` used only when all digits are `9` |

### Step-by-Step Walkthrough

For `a = [1, 2, 3]`:

- `i = 2`: `a[2] = 3 < 9` -> increment to `4`, return `[1, 2, 4]`.

For `a = [9, 9]`:

- `i = 1`: sets `a[1] = 0`.
- `i = 0`: sets `a[0] = 0`.
- Allocates `r = new int[3]`, sets `r[0] = 1`, returns `[1, 0, 0]`.

### Edge Cases

- Single digit `[9]`: returns `[1, 0]`.
- Single digit `[0]`: returns `[1]`.

### Complexity Analysis

- **Time Complexity:** $O(n)$ — worst case traverses all digits once (e.g., all `9`s).
- **Space Complexity:** $O(1)$ auxiliary (or $O(n)$ for the newly allocated output array when all digits are `9`).
