# 22. Generate Parentheses

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Backtracking with open/close counters and reusable `StringBuilder`
- **Problem Link:** https://leetcode.com/problems/generate-parentheses/
- **Submission:** [#2223002787](https://leetcode.com/problems/generate-parentheses/submissions/2223002787/) — Accepted (`8 / 8 testcases passed`)
- **Solved At:** Dec 23, 2026 09:52 IST (`2026-12-23T04:22:49Z`)
- **Runtime:** 1 ms (Beats 92.65%)
- **Memory:** 43.89 MB (Beats 72.24%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public List<String> generateParenthesis(int a) {
        List<String> b = new java.util.ArrayList<>();
        go(b, new StringBuilder(), 0, 0, a);
        return b;
    }

    private void go(List<String> a, StringBuilder b, int c, int d, int e) {
        if (b.length() == e * 2) {
            a.add(b.toString());
            return;
        }
        if (c < e) {
            b.append('(');
            go(a, b, c + 1, d, e);
            b.deleteCharAt(b.length() - 1);
        }
        if (d < c) {
            b.append(')');
            go(a, b, c, d + 1, e);
            b.deleteCharAt(b.length() - 1);
        }
    }
}
```

## Explanation

### Approach: Backtracking with Open/Close Counters and Reusable `StringBuilder`
Build valid combinations character by character using a single mutable `StringBuilder`. Only branch to append `'('` if fewer than `n` opening brackets have been used, and only branch to append `')'` if fewer closing brackets than opening brackets have been used. This prunes every invalid prefix before it is ever generated.

### Variable Mapping
| Scope | Variable | Meaning |
|-------|----------|---------|
| `generateParenthesis` | `a` | Target number of parenthesis pairs `n` |
| `generateParenthesis` | `b` | Result list `ArrayList<String>` collecting all valid combinations |
| `go` | `a` | Result list passed down through recursion |
| `go` | `b` | Reusable `StringBuilder` holding the current partial sequence |
| `go` | `c` | Count of `'('` appended so far |
| `go` | `d` | Count of `')'` appended so far |
| `go` | `e` | Target number of parenthesis pairs `n` |

### Step-by-Step Walkthrough
1. Initialize empty result list `b` and invoke `go(b, new StringBuilder(), 0, 0, a)`.
2. **Base case:** when `b.length() == e * 2`, all `e` opening and `e` closing brackets have been placed validly — snapshot `b.toString()` into `a` and return.
3. **Add `'('` branch:** if `c < e`, append `'('`, recurse with `c + 1`, then undo via `b.deleteCharAt(b.length() - 1)`.
4. **Add `')'` branch:** if `d < c`, append `')'`, recurse with `d + 1`, then undo via `b.deleteCharAt(b.length() - 1)`.
5. Return the accumulated list `b`.

### Edge Cases
- **`n = 1`:** only `"()"` satisfies `d <= c <= 1`.
- **No invalid prefixes:** enforcing `d < c` guarantees the running balance never drops below zero.
- **Buffer reuse:** `deleteCharAt(b.length() - 1)` restores `b` cleanly on backtrack so intermediate strings are not allocated until a complete answer is found.

### Complexity Analysis
- **Time Complexity:** $O(4^n / \sqrt{n})$ — proportional to the $n$-th Catalan number $C_n$ of valid sequences generated.
- **Space Complexity:** $O(n)$ auxiliary — recursion depth and `StringBuilder` length are both bounded by $2n$ (excluding the output list).
