# 45. Jump Game II

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Greedy BFS-layer farthest-reach scan
- **Problem Link:** https://leetcode.com/problems/jump-game-ii/
- **Submission:** [#2223012209](https://leetcode.com/problems/jump-game-ii/submissions/2223012209/) — Accepted (`111 / 111 testcases passed`)
- **Solved At:** Dec 23, 2026 10:08 IST (`2026-12-23T04:38:27Z`)
- **Runtime:** 2 ms (Beats 66.41%)
- **Memory:** 46.73 MB (Beats 55.81%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public int jump(int[] a) {
        int b = 0;
        int c = 0;
        int d = 0;
        for (int e = 0; e < a.length - 1; e++) {
            d = Math.max(d, e + a[e]);
            if (e == c) {
                b++;
                c = d;
            }
        }
        return b;
    }
}
```

## Explanation

### Approach: Greedy BFS-Layer Farthest-Reach Scan
Treat indices reachable within the same minimum jump count as a single BFS layer ending at `c`. Scan `e` from `0` to `a.length - 2`, continuously updating `d` to the farthest index reachable from the current layer. Whenever `e` hits the layer boundary `c`, commit one jump (`b++`) and extend the boundary to `d`.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Input array of maximum jump lengths (`nums`) |
| `b` | Minimum number of jumps taken so far |
| `c` | End index of the current jump layer |
| `d` | Farthest index reachable from any index in the current layer |
| `e` | Loop index scanning `0` through `a.length - 2` |

### Step-by-Step Walkthrough
1. Initialize `b = 0`, `c = 0`, and `d = 0`.
2. Loop `e` from `0` to `a.length - 2` (we stop before the last index because landing on it requires no further jump):
   - Update `d = Math.max(d, e + a[e])`.
   - If `e == c`, increment `b++` and advance the layer end `c = d`.
3. Return `b`.

### Edge Cases
- **Single-element array (e.g., `[0]`):** loop condition `e < 0` skips immediately, returning `0`.
- **First jump reaches the end directly (e.g., `[5, 1, 1, 1]`):** at `e = 0`, `e == c` increments `b` to `1` and sets `c = 5`; no further boundary is reached before `a.length - 1`, returning `1`.
- **Internal zeros (e.g., `[2, 3, 0, 1, 4]`):** guaranteed reachable by constraints; `d` skips cleanly past the zero.

### Complexity Analysis
- **Time Complexity:** $O(n)$ — single linear pass across $n - 1$ indices.
- **Space Complexity:** $O(1)$ — constant scalar variables only.
