# 42. Trapping Rain Water

- **Difficulty:** Hard
- **Language:** Java
- **Approach:** Two-pointer running left/right maximum heights
- **Problem Link:** https://leetcode.com/problems/trapping-rain-water/
- **Submission:** [#2223011090](https://leetcode.com/problems/trapping-rain-water/submissions/2223011090/) — Accepted (`326 / 326 testcases passed`)
- **Solved At:** Dec 23, 2026 10:06 IST (`2026-12-23T04:36:22Z`)
- **Runtime:** 1 ms (Beats 99.81%)
- **Memory:** 47.14 MB (Beats 63.78%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public int trap(int[] a) {
        int b = 0;
        int c = a.length - 1;
        int d = 0;
        int e = 0;
        int f = 0;
        while (b < c) {
            if (a[b] < a[c]) {
                if (a[b] >= d) {
                    d = a[b];
                } else {
                    f += d - a[b];
                }
                b++;
            } else {
                if (a[c] >= e) {
                    e = a[c];
                } else {
                    f += e - a[c];
                }
                c--;
            }
        }
        return f;
    }
}
```

## Explanation

### Approach: Two-Pointer Running Left/Right Maximum Heights
Advance whichever pointer (`b` or `c`) currently sits on the shorter bar. Because the opposite side is guaranteed to hold a bar at least as tall, the water level above the shorter side is bounded strictly by its own running maximum (`d` on the left, `e` on the right). Either update that running maximum or add `max - height` to total trapped water `f`.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Input elevation map array (`height`) |
| `b` | Left pointer (initialized to `0`) |
| `c` | Right pointer (initialized to `a.length - 1`) |
| `d` | Running maximum bar height seen from the left |
| `e` | Running maximum bar height seen from the right |
| `f` | Accumulated total trapped rainwater volume |

### Step-by-Step Walkthrough
1. Initialize `b = 0`, `c = a.length - 1`, `d = 0`, `e = 0`, and `f = 0`.
2. While `b < c`:
   - If `a[b] < a[c]`: if `a[b] >= d`, update `d = a[b]`; else add `d - a[b]` to `f`. Increment `b`.
   - Else: if `a[c] >= e`, update `e = a[c]`; else add `e - a[c]` to `f`. Decrement `c`.
3. Return `f`.

### Edge Cases
- **Fewer than 3 bars (e.g., `[]`, `[4]`, `[4, 2]`):** loop finishes immediately or records `0` trapped water, returning `0`.
- **Strictly monotonic bars (ascending or descending):** running max updates every step; `f` stays `0`.
- **Flat plateau with zeros:** safely adds `d - 0` or `e - 0` only when bounded on both sides.

### Complexity Analysis
- **Time Complexity:** $O(n)$ — single inward pass visiting each bar at most once.
- **Space Complexity:** $O(1)$ — constant scalar variables only, avoiding prefix/suffix arrays or a stack.
