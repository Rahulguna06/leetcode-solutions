# 17. Letter Combinations of a Phone Number

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Backtracking DFS with phone keypad lookup table and reusable `StringBuilder`
- **Problem Link:** https://leetcode.com/problems/letter-combinations-of-a-phone-number/
- **Submission:** [#2222999920](https://leetcode.com/problems/letter-combinations-of-a-phone-number/submissions/2222999920/) — Accepted (`24 / 24 testcases passed`)
- **Solved At:** Dec 23, 2026 09:48 IST (`2026-12-23T04:18:06Z`)
- **Runtime:** 0 ms (Beats 100.00%)
- **Memory:** 43.01 MB (Beats 51.57%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public List<String> letterCombinations(String a) {
        List<String> b = new java.util.ArrayList<>();
        if (a == null || a.length() == 0) {
            return b;
        }
        String[] c = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
        go(a, 0, c, new StringBuilder(), b);
        return b;
    }

    private void go(String a, int b, String[] c, StringBuilder d, List<String> e) {
        if (b == a.length()) {
            e.add(d.toString());
            return;
        }
        String f = c[a.charAt(b) - '0'];
        for (int g = 0; g < f.length(); g++) {
            d.append(f.charAt(g));
            go(a, b + 1, c, d, e);
            d.deleteCharAt(d.length() - 1);
        }
    }
}
```

## Explanation

### Approach: Backtracking DFS with Phone Keypad Lookup Table and Reusable `StringBuilder`
Map digits `'2'`–`'9'` to their corresponding phone keypad letter groups in array `c`. Explore combinations depth-first with helper `go`, appending one letter per digit to a single shared `StringBuilder`, recording `d.toString()` at depth `a.length()`, and backtracking via `deleteCharAt` to avoid allocating intermediate strings.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Input digit string (`digits`) |
| `b` | Result list in `letterCombinations`; current digit index (recursion depth) in `go` |
| `c` | Phone keypad mapping array (`""` for `0` and `1`, letters for `2`–`9`) |
| `d` | Reusable `StringBuilder` buffer storing the partial combination in `go` |
| `e` | Output `List<String>` accumulating completed combinations in `go` |
| `f` | Letter group string corresponding to digit `a.charAt(b)` |
| `g` | Loop index traversing characters of `f` |

### Step-by-Step Walkthrough
1. Guard against `null` or empty string `a`, returning an empty list `b`.
2. Initialize keypad lookup table `c` indexed by digit `0`–`9`.
3. Call `go(a, 0, c, new StringBuilder(), b)`:
   - Base case: when `b == a.length()`, add `d.toString()` to `e` and return.
   - Lookup `f = c[a.charAt(b) - '0']`.
   - For each character index `g` in `f`, append `f.charAt(g)` to `d`, recurse with `b + 1`, then remove the last character to backtrack.
4. Return `b`.

### Edge Cases
- **Empty or `null` input:** returns an empty list `[]` rather than `[""]`.
- **Digits `7` and `9`:** map to 4-letter groups (`"pqrs"` and `"wxyz"`), handled naturally by `f.length()`.
- **Single digit (e.g., `"2"`):** recurses once per mapped letter and returns `["a", "b", "c"]`.

### Complexity Analysis
- **Time Complexity:** $O(4^n \cdot n)$ — at most $4^n$ combinations for $n$ digits (digits `7`/`9`), each copied in $O(n)$ via `toString()`.
- **Space Complexity:** $O(n)$ auxiliary for the recursion stack and `StringBuilder` buffer (excluding the output list).
