# 6. Zigzag Conversion

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Row StringBuilder buckets with bouncing direction flag
- **Problem Link:** https://leetcode.com/problems/zigzag-conversion/
- **Submission:** [#2222995939](https://leetcode.com/submissions/detail/2222995939/) — Accepted (`1158 / 1158 testcases passed`)
- **Solved At:** Dec 23, 2026 09:41 IST (`2026-12-23T04:11:07Z`)
- **Runtime:** 6 ms (Beats 81.70%)
- **Memory:** 46.22 MB (Beats 32.48%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public String convert(String a, int b) {
        if (b == 1 || a.length() <= b) {
            return a;
        }
        StringBuilder[] c = new StringBuilder[b];
        for (int d = 0; d < b; d++) {
            c[d] = new StringBuilder();
        }
        int e = 0;
        int f = 1;
        for (int g = 0; g < a.length(); g++) {
            c[e].append(a.charAt(g));
            if (e == 0) {
                f = 1;
            } else if (e == b - 1) {
                f = -1;
            }
            e += f;
        }
        StringBuilder h = new StringBuilder();
        for (StringBuilder i : c) {
            h.append(i);
        }
        return h.toString();
    }
}
```

## Explanation

### Approach: Simulate Row-by-Row Placement
Instead of allocating a full 2D character grid (mostly empty spaces), keep one `StringBuilder` per row and bounce a row cursor `e` down (`+1`) and up (`-1`) whenever it hits row `0` or row `numRows - 1`.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Input string `s` |
| `b` | Number of rows `numRows` |
| `c` | Array of `b` `StringBuilder` row buffers |
| `d` | Initialization index for creating each `StringBuilder` |
| `e` | Current row index (`0 .. b - 1`) |
| `f` | Step direction (`+1` going down, `-1` going up) |
| `g` | Character index in `a` |
| `h` | Final concatenated `StringBuilder` |
| `i` | Row `StringBuilder` during final merge |

### Step-by-Step Walkthrough
1. Early return `a` if `b == 1` or `a.length() <= b` (no zigzag folding occurs).
2. Create `b` empty `StringBuilder` objects in `c`.
3. Start at row `e = 0`, direction `f = 1`.
4. For each character `a.charAt(g)`:
   - Append it to row `c[e]`.
   - Flip direction to `+1` at the top row (`e == 0`) and `-1` at the bottom row (`e == b - 1`).
   - Move `e += f`.
5. Concatenate all row builders into `h` and return `h.toString()`.

### Edge Cases
- **`numRows = 1`**: guarded early — without the check, `e += f` would index out of bounds!
- **`s.length() <= numRows`**: every character sits in its own row, so the output equals `s`.

### Complexity Analysis
- **Time Complexity:** $O(n)$ — each character is appended once and concatenated once.
- **Space Complexity:** $O(n)$ — row buffers collectively store all `n` characters.
