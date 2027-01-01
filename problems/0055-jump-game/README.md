# 55. Jump Game

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Greedy farthest-reachable index scan
- **Problem Link:** https://leetcode.com/problems/jump-game/
- **Submission:** [#2226683901](https://leetcode.com/problems/jump-game/submissions/2226683901/) — Accepted (`178 / 178 testcases passed`)
- **Solved At:** Dec 28, 2026 19:30 IST (`2026-12-28T14:00:31Z`)
- **Runtime:** 2 ms (Beats 98.76%)
- **Memory:** 47.29 MB (Beats 75.87%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public boolean canJump(int[] a) {
        int m = 0;
        for (int i = 0; i < a.length; i++) {
            if (i > m) {
                return false;
            }
            m = Math.max(m, i + a[i]);
            if (m >= a.length - 1) {
                return true;
            }
        }
        return true;
    }
}
```

## Explanation

### Approach: Greedy Farthest-Reachable Index Scan

We track the farthest index `m` reachable from indices visited so far. While scanning left to right, if we encounter an index `i > m`, that position is unreachable and we return `false`. Otherwise we extend `m = Math.max(m, i + a[i])` and return `true` early once `m >= a.length - 1`.

### Variable Mapping

| Variable | Meaning |
| --- | --- |
| `a` | Input jump-length array (`nums`) |
| `m` | Farthest index reachable from indices `0..i` |
| `i` | Current index being inspected |

### Step-by-Step Walkthrough

For `a = [2, 3, 1, 1, 4]`:

- Init: `m = 0`
- `i = 0`: `0 <= 0`, `m = max(0, 2) = 2` (`< 4`)
- `i = 1`: `1 <= 2`, `m = max(2, 4) = 4` (`>= 4`) -> returns `true`.

For `a = [3, 2, 1, 0, 4]`:

- `i = 0`: `m = 3`
- `i = 1`: `m = 3`
- `i = 2`: `m = 3`
- `i = 3`: `m = 3`
- `i = 4`: `4 > 3` -> returns `false`.

### Edge Cases

- Single-element array (e.g., `[0]`): at `i = 0`, `m = 0 >= 0` -> returns `true`.
- Leading zero with length > 1 (e.g., `[0, 1]`): `i = 0` gives `m = 0`; `i = 1 > m` -> returns `false`.
- Large jump at start exceeding `a.length - 1`: exits early and returns `true`.

### Complexity Analysis

- **Time Complexity:** $O(n)$ — single pass over the array of length $n$.
- **Space Complexity:** $O(1)$ — constant extra variables (`m`, `i`).
