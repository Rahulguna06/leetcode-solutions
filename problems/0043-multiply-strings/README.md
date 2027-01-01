# 43. Multiply Strings

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Grade-school digit multiplication into `int[m + n]` accumulator
- **Problem Link:** https://leetcode.com/problems/multiply-strings/
- **Submission:** [#2223011353](https://leetcode.com/problems/multiply-strings/submissions/2223011353/) — Accepted (`311 / 311 testcases passed`)
- **Solved At:** Dec 23, 2026 10:06 IST (`2026-12-23T04:36:53Z`)
- **Runtime:** 3 ms (Beats 96.39%)
- **Memory:** 43.04 MB (Beats 59.00%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public String multiply(String a, String b) {
        if (a.equals("0") || b.equals("0")) {
            return "0";
        }
        int c = a.length();
        int d = b.length();
        int[] e = new int[c + d];
        for (int f = c - 1; f >= 0; f--) {
            for (int g = d - 1; g >= 0; g--) {
                int h = (a.charAt(f) - '0') * (b.charAt(g) - '0');
                int i = h + e[f + g + 1];
                e[f + g + 1] = i % 10;
                e[f + g] += i / 10;
            }
        }
        StringBuilder j = new StringBuilder();
        for (int k : e) {
            if (j.length() > 0 || k != 0) {
                j.append(k);
            }
        }
        return j.length() == 0 ? "0" : j.toString();
    }
}
```

## Explanation

### Approach: Grade-School Digit Multiplication into `int[m + n]` Accumulator
The product of a `c`-digit and `d`-digit non-negative integer has at most `c + d` digits. Multiply every digit pair `(f, g)` from right to left and accumulate into `e[f + g + 1]` (ones place) and carry into `e[f + g]`. Finally, stream `e` into a `StringBuilder` while skipping leading zeros.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | First decimal string (`num1`) |
| `b` | Second decimal string (`num2`) |
| `c` | Length of `a` ($m$) |
| `d` | Length of `b` ($n$) |
| `e` | Result digit accumulator array of length `c + d` |
| `f` | Outer digit index in `a` (`c - 1` down to `0`) |
| `g` | Inner digit index in `b` (`d - 1` down to `0`) |
| `h` | Single-digit product `(a.charAt(f) - '0') * (b.charAt(g) - '0')` |
| `i` | Sum `h + e[f + g + 1]` before splitting digit and carry |
| `j` | `StringBuilder` constructing the final decimal string |
| `k` | Current digit value when iterating through `e` |

### Step-by-Step Walkthrough
1. Short-circuit returning `"0"` if either `a` or `b` equals `"0"`.
2. Allocate `int[] e = new int[c + d]`.
3. Loop `f` from `c - 1` down to `0` and `g` from `d - 1` down to `0`:
   - Compute `h = (a.charAt(f) - '0') * (b.charAt(g) - '0')`.
   - Compute `i = h + e[f + g + 1]`.
   - Store `e[f + g + 1] = i % 10` and add carry `e[f + g] += i / 10`.
4. Append each digit `k` of `e` to `StringBuilder j`, skipping leading zeros (`j.length() > 0 || k != 0`).
5. Return `j.length() == 0 ? "0" : j.toString()`.

### Edge Cases
- **Either operand is `"0"`:** immediately returns `"0"` without allocating `e`.
- **No leading zero needed vs. one leading zero:** e.g., `"9" * "9" = "81"` fills both slots, while `"2" * "3" = "6"` skips `e[0] = 0`.
- **Very large integers (up to 200 digits):** avoids `BigInteger` and integer overflow completely.

### Complexity Analysis
- **Time Complexity:** $O(m \cdot n)$ — nested loops multiply every digit pair once.
- **Space Complexity:** $O(m + n)$ — accumulator array `e` and output `StringBuilder` `j`.
