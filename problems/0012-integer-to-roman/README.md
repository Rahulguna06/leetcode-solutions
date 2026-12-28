# 12. Integer to Roman

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Greedy subtraction with descending value/symbol lookup tables
- **Problem Link:** https://leetcode.com/problems/integer-to-roman/
- **Submission:** [#2222998052](https://leetcode.com/problems/integer-to-roman/submissions/2222998052/) — Accepted (`3999 / 3999 testcases passed`)
- **Solved At:** Dec 23, 2026 09:44 IST (`2026-12-23T04:14:55Z`)
- **Runtime:** 6 ms (Beats 99.40%)
- **Memory:** 45.94 MB (Beats 39.55%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public String intToRoman(int a) {
        int[] b = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        String[] c = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
        StringBuilder d = new StringBuilder();
        for (int e = 0; e < b.length; e++) {
            while (a >= b[e]) {
                a -= b[e];
                d.append(c[e]);
            }
        }
        return d.toString();
    }
}
```

## Explanation

### Approach: Greedy Subtraction with Descending Value/Symbol Lookup Tables
List all 13 canonical Roman numeral tokens (including the 6 subtractive pairs `CM`, `CD`, `XC`, `XL`, `IX`, `IV`) in strictly descending value order. Repeatedly subtract the largest value `b[e]` that does not exceed the remaining integer `a` and append its matching token `c[e]` to `StringBuilder d`.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Remaining integer value to convert (starts as input `num`) |
| `b` | Descending array of 13 Roman numeral integer values |
| `c` | Parallel array of 13 Roman numeral symbol strings |
| `d` | Output `StringBuilder` accumulating the numeral |
| `e` | Table index iterating from `0` to `b.length - 1` |

### Step-by-Step Walkthrough
1. Define parallel descending lookup arrays `b` (values) and `c` (symbols), covering `1000` down to `1` including subtractive forms.
2. Initialize empty `StringBuilder d`.
3. For each index `e` from `0` to `12`:
   - While `a >= b[e]`, subtract `a -= b[e]` and append `c[e]` to `d`.
4. Return `d.toString()`.

### Edge Cases
- **Minimum input (`1`):** skips all entries until `e = 12` and returns `"I"`.
- **Subtractive values (`4, 9, 40, 90, 400, 900`):** matched directly as single table entries so no post-processing is needed.
- **Maximum input (`3999`):** emits `"MMMCMXCIX"` across `M` (3×), `CM`, `XC`, `IX`.

### Complexity Analysis
- **Time Complexity:** $O(1)$ — input is bounded to `1..3999`, table has a fixed 13 entries, and at most 15 symbol appends occur.
- **Space Complexity:** $O(1)$ — fixed-size lookup arrays and output string bounded by 15 characters.
