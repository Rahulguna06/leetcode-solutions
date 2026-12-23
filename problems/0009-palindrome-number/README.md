# 9. Palindrome Number

- **Difficulty:** Easy
- **Language:** Java
- **Approach:** Reverse only the lower half of the integer (no string conversion)
- **Problem Link:** https://leetcode.com/problems/palindrome-number/
- **Submission:** [#2222996887](https://leetcode.com/submissions/detail/2222996887/) — Accepted (`11515 / 11515 testcases passed`)
- **Solved At:** Dec 23, 2026 09:42 IST (`2026-12-23T04:12:48Z`)
- **Runtime:** 16 ms (Beats 26.20%)
- **Memory:** 45.46 MB (Beats 50.53%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public boolean isPalindrome(int a) {
        if (a < 0 || (a % 10 == 0 && a != 0)) {
            return false;
        }
        int b = 0;
        while (a > b) {
            b = b * 10 + a % 10;
            a /= 10;
        }
        return a == b || a == b / 10;
    }
}
```

## Explanation

### Approach: Half-Integer Reversal
Converting to a string uses extra memory, and reversing the entire integer can overflow. By reversing **only the second half** of the digits until `reversed >= remaining`, we avoid both overflow and extra space.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Remaining upper half of input `x` |
| `b` | Reversed lower half built from the right |

### Step-by-Step Walkthrough
1. Reject negative numbers (leading `'-'` never mirrors) and non-zero numbers ending in `0` (cannot start with `0`).
2. Initialize `b = 0`.
3. While `a > b`, shift the last digit of `a` onto `b`:
   - `b = b * 10 + a % 10`
   - `a /= 10`
4. When the loop ends:
   - **Even digit count** (e.g. `1221` → `a = 12, b = 12`): palindrome iff `a == b`.
   - **Odd digit count** (e.g. `12321` → `a = 12, b = 123`): the middle digit sits at the ones place of `b`, so ignore it with `a == b / 10`.

### Edge Cases
- **`0`**: passes the guard (`a != 0` is false), loop doesn't run, returns `0 == 0` (`true`).
- **`10`**: caught immediately by `a % 10 == 0 && a != 0` → `false`. (Without that guard, `a = 1, b = 0` → `a = 0, b = 1` → `0 == 1 / 10` would wrongly return `true`!)

### Complexity Analysis
- **Time Complexity:** $O(\log_{10} x)$ — processes half the digits of `x`.
- **Space Complexity:** $O(1)$ — constant variables only.
