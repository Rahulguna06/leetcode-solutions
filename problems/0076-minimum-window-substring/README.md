# 76. Minimum Window Substring

- **Difficulty:** Hard
- **Language:** Java
- **Approach:** Sliding window with fixed ASCII deficit array and remaining-required counter
- **Problem Link:** https://leetcode.com/problems/minimum-window-substring/
- **Submission:** [#2229259189](https://leetcode.com/problems/minimum-window-substring/submissions/2229259189/) — Accepted (`268 / 268 testcases passed`)
- **Solved At:** Jan 01, 2027 11:52
- **Runtime:** 2 ms (Beats 100.00%)
- **Memory:** 46.21 MB (Beats 46.61%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public String minWindow(String a, String b) {
        int c = a.length();
        int d = b.length();
        if (c < d) {
            return "";
        }
        int[] e = new int[128];
        for (int f = 0; f < d; f++) {
            e[b.charAt(f)]++;
        }
        int g = 0;
        int h = 0;
        int i = d;
        int j = 0;
        int k = Integer.MAX_VALUE;
        char[] l = a.toCharArray();
        while (h < c) {
            if (e[l[h++]]-- > 0) {
                i--;
            }
            while (i == 0) {
                if (h - g < k) {
                    k = h - g;
                    j = g;
                }
                if (e[l[g++]]++ == 0) {
                    i++;
                }
            }
        }
        return k == Integer.MAX_VALUE ? "" : a.substring(j, j + k);
    }
}
```

## Explanation

### Approach: Sliding Window with ASCII Frequency Deficit

Count required characters from `b` in a 128-slot ASCII array `e` and set `i = d` (total required characters still missing). Expand the right edge `h`: decrement `e[l[h]]`, and if it was positive before decrementing, a needed character was matched so decrement `i`. Whenever `i == 0`, the window `[g, h)` covers all of `b`; update the best window `(j, k)` and shrink from the left edge `g`, incrementing `i` as soon as a required character's count rises above `0`.

### Variable Mapping

| Variable | Meaning |
| --- | --- |
| `a` | Source string (`s`) |
| `b` | Target string (`t`) |
| `c` | Length of `a` |
| `d` | Length of `b` |
| `e` | ASCII frequency deficit array (length `128`) |
| `f` | Loop index when populating `e` from `b` |
| `g` | Left pointer of sliding window |
| `h` | Right pointer (exclusive) of sliding window |
| `i` | Count of required characters still missing from window |
| `j` | Start index of best window found |
| `k` | Length of best window found (`Integer.MAX_VALUE` if none) |
| `l` | Character array copy of `a` for fast indexing |

### Step-by-Step Walkthrough

For `a = "ADOBECODEBANC", b = "ABC"`:

- Init: `e['A'] = e['B'] = e['C'] = 1`, `i = 3`.
- Expand to `h = 6` (`"ADOBEC"`): `i = 0`, record `j = 0, k = 6`. Shrink `g = 0` (`'A'`): `i = 1, g = 1`.
- Expand to `h = 11` (`[1, 11)` `"DOBECODEBA"`): `i = 0`. Shrink `g` to `5` (`"CODEBA"`, length `6`, not shorter), then dropping `'C'` sets `i = 1, g = 6`.
- Expand to `h = 13` (`[6, 13)` `"ODEBANC"`): `i = 0`. Shrink `g` to `9` (`"BANC"`, length `4 < 6`), record `j = 9, k = 4`. Dropping `'B'` sets `i = 1, g = 10`.
- Loop ends; returns `a.substring(9, 13) = "BANC"`.

### Edge Cases

- `c < d`: returns `""` immediately.
- No valid window exists: `k` stays `Integer.MAX_VALUE`, returning `""`.
- Duplicate characters in `b`: `e[ch]` stores exact multiplicity, and `i` counts total characters including duplicates.

### Complexity Analysis

- **Time Complexity:** $O(c + d)$ — each pointer `g` and `h` advances across `a` at most once.
- **Space Complexity:** $O(c)$ — `char[] l = a.toCharArray()` allocates length `c` alongside the fixed `128`-element array `e`.
