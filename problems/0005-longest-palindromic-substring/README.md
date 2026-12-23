# 5. Longest Palindromic Substring

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Expand around every odd and even palindrome center
- **Problem Link:** https://leetcode.com/problems/longest-palindromic-substring/
- **Submission:** [#2222994925](https://leetcode.com/submissions/detail/2222994925/) — Accepted (`145 / 145 testcases passed`)
- **Solved At:** Dec 23, 2026 09:39 IST (`2026-12-23T04:09:16Z`)
- **Runtime:** 15 ms (Beats 67.01%)
- **Memory:** 43.02 MB (Beats 64.60%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public String longestPalindrome(String a) {
        if (a == null || a.length() < 1) {
            return "";
        }
        int b = 0;
        int c = 0;
        for (int d = 0; d < a.length(); d++) {
            int e = expand(a, d, d);
            int f = expand(a, d, d + 1);
            int g = Math.max(e, f);
            if (g > c - b + 1) {
                b = d - (g - 1) / 2;
                c = d + g / 2;
            }
        }
        return a.substring(b, c + 1);
    }

    private int expand(String a, int b, int c) {
        while (b >= 0 && c < a.length() && a.charAt(b) == a.charAt(c)) {
            b--;
            c++;
        }
        return c - b - 1;
    }
}
```

## Explanation

### Approach: Expand Around Center
Every palindrome mirrors around either a **single character** (odd length, e.g. `"racecar"`) or the **gap between two adjacent characters** (even length, e.g. `"abba"`). Expanding outward from all `2n - 1` centers finds the longest palindrome in $O(1)$ extra space.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Input string `s` |
| `b`, `c` | Start and end indices (inclusive) of the best palindrome so far |
| `d` | Current center index |
| `e` | Longest odd-length palindrome centered at `(d, d)` |
| `f` | Longest even-length palindrome centered at `(d, d + 1)` |
| `g` | `Math.max(e, f)` |

### Step-by-Step Walkthrough
1. Handle `null` or empty string by returning `""`.
2. Initialize best range `b = 0, c = 0` (length `1`).
3. For each center `d`, expand both `(d, d)` and `(d, d + 1)`.
4. Inside `expand(a, left, right)`, step outward while bounds hold and characters match. Once the loop stops, `left` and `right` are one position **past** the palindrome ends, so its length is `right - left - 1`.
5. If `g` beats the current best length `c - b + 1`, update:
   - `b = d - (g - 1) / 2`
   - `c = d + g / 2`
   These two integer-division formulas work cleanly for both odd and even `g`!
6. Return `a.substring(b, c + 1)`.

### Edge Cases
- **Single-character string `"x"`**: returns `"x"`.
- **All distinct characters `"abc"`**: keeps length `1` and returns `"a"`.
- **Even palindrome `"cbbd"`**: `(1, 2)` yields `g = 2`, updating `b = 1, c = 2` → `"bb"`.

### Complexity Analysis
- **Time Complexity:** $O(n^2)$ — `n` centers, each expanding up to `O(n)`.
- **Space Complexity:** $O(1)$ — no DP table required.
