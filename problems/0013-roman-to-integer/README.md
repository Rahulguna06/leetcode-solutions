# 13. Roman to Integer

- **Difficulty:** Easy
- **Language:** Java
- **Approach:** Right-to-left scan subtracting smaller preceding numerals
- **Problem Link:** https://leetcode.com/problems/roman-to-integer/
- **Submission:** [#2222998242](https://leetcode.com/problems/roman-to-integer/submissions/2222998242/) — Accepted (`3999 / 3999 testcases passed`)
- **Solved At:** Dec 23, 2026 09:45 IST (`2026-12-23T04:15:15Z`)
- **Runtime:** 5 ms (Beats 99.59%)
- **Memory:** 46.02 MB (Beats 39.44%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public int romanToInt(String a) {
        int b = 0;
        int c = 0;
        for (int d = a.length() - 1; d >= 0; d--) {
            int e = val(a.charAt(d));
            if (e < c) {
                b -= e;
            } else {
                b += e;
            }
            c = e;
        }
        return b;
    }

    private int val(char a) {
        switch (a) {
            case 'I': return 1;
            case 'V': return 5;
            case 'X': return 10;
            case 'L': return 50;
            case 'C': return 100;
            case 'D': return 500;
            case 'M': return 1000;
            default: return 0;
        }
    }
}
```

## Explanation

### Approach: Right-to-Left Scan Subtracting Smaller Preceding Numerals
Scan the Roman numeral string from right to left while tracking the previous symbol's value `c`. Whenever the current symbol's value `e` is strictly smaller than `c`, it belongs to a subtractive pair (such as `I` before `V` in `IV`), so subtract `e` from total `b`; otherwise add `e` to `b`.

### Variable Mapping
| Scope | Variable | Meaning |
|-------|----------|---------|
| `romanToInt` | `a` | Input Roman numeral string (`s`) |
| `romanToInt` | `b` | Accumulated integer result |
| `romanToInt` | `c` | Value of the previous numeral seen to the right |
| `romanToInt` | `d` | Loop index scanning `a` from right to left |
| `romanToInt` | `e` | Numeric value of `a.charAt(d)` from `val(...)` |
| `val` | `a` | Single Roman numeral character to decode |

### Step-by-Step Walkthrough
1. Initialize total `b = 0` and previous value `c = 0`.
2. Iterate `d` from `a.length() - 1` down to `0`:
   - Decode `e = val(a.charAt(d))` via the `switch` helper.
   - If `e < c`, subtract `b -= e`; otherwise add `b += e`.
   - Update `c = e`.
3. Return `b`.

### Edge Cases
- **Single numeral (e.g., `"I"`, `"M"`):** `c = 0`, so `e < c` is false and its value is added.
- **Subtractive notation (e.g., `"MCMXCIV"`):** `I(1) < V(5)`, `X(10) < C(100)`, and `C(100) < M(1000)` each trigger subtraction, yielding `1994`.
- **Repeated equal numerals (e.g., `"III"`):** `e == c` takes the `else` branch and adds each symbol.

### Complexity Analysis
- **Time Complexity:** $O(n)$ — single reverse pass over the string with $O(1)$ switch lookup per character.
- **Space Complexity:** $O(1)$ — uses only scalar integer variables.
