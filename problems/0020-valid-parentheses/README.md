# 20. Valid Parentheses

- **Difficulty:** Easy
- **Language:** Java
- **Approach:** Fixed-size char array stack storing expected closing brackets
- **Problem Link:** https://leetcode.com/problems/valid-parentheses/
- **Submission:** [#2223000726](https://leetcode.com/problems/valid-parentheses/submissions/2223000726/) — Accepted (`103 / 103 testcases passed`)
- **Solved At:** Dec 23, 2026 09:49 IST (`2026-12-23T04:19:25Z`)
- **Runtime:** 1 ms (Beats 99.88%)
- **Memory:** 42.47 MB (Beats 89.66%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public boolean isValid(String a) {
        char[] b = new char[a.length()];
        int c = 0;
        for (int d = 0; d < a.length(); d++) {
            char e = a.charAt(d);
            if (e == '(') {
                b[c++] = ')';
            } else if (e == '[') {
                b[c++] = ']';
            } else if (e == '{') {
                b[c++] = '}';
            } else if (c == 0 || b[--c] != e) {
                return false;
            }
        }
        return c == 0;
    }
}
```

## Explanation

### Approach: Fixed-Size Char Array Stack Storing Expected Closing Brackets
Instead of pushing opening brackets and mapping them later on pop, push the **expected closing bracket** onto a primitive `char[]` stack `b`. Any closing bracket simply needs to match `b[--c]`.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Input bracket string `s` |
| `b` | Fixed-size `char[]` stack holding expected closing brackets |
| `c` | Stack size / next write index (top element is at `c - 1`) |
| `d` | Loop index traversing `a` |
| `e` | Current character `a.charAt(d)` |

### Step-by-Step Walkthrough
1. Allocate a `char[]` array `b` of length `a.length()` (maximum possible stack depth) and initialize stack pointer `c = 0`.
2. Iterate `d` from `0` to `a.length() - 1`, reading `e = a.charAt(d)`:
   - If `e == '('`, push `')'` via `b[c++] = ')'`.
   - If `e == '['`, push `']'` via `b[c++] = ']'`.
   - If `e == '{'`, push `'}'` via `b[c++] = '}'`.
   - Otherwise (`e` is a closing bracket): if the stack is empty (`c == 0`) or the popped expected bracket does not match (`b[--c] != e`), return `false`.
3. After processing all characters, return `c == 0` so no unmatched opening brackets remain.

### Edge Cases
- **Single closing bracket (e.g., `")"`):** `c == 0` catches the underflow immediately and returns `false`.
- **Interleaved mismatch (e.g., `"([)]"`):** expected top is `']'` when `')'` arrives, so `b[--c] != e` returns `false`.
- **Unclosed openings (e.g., `"((("`):** loop completes with `c == 3`, so `c == 0` returns `false`.

### Complexity Analysis
- **Time Complexity:** $O(n)$ — single pass over the string with $O(1)$ array stack operations per character.
- **Space Complexity:** $O(n)$ — for the `char[]` stack `b` of size `a.length()`.
