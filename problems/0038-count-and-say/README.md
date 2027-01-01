# 38. Count and Say

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Iterative run-length encoding with `StringBuilder`
- **Problem Link:** https://leetcode.com/problems/count-and-say/
- **Submission:** [#2223009445](https://leetcode.com/problems/count-and-say/submissions/2223009445/) — Accepted (`30 / 30 testcases passed`)
- **Solved At:** Dec 23, 2026 10:03 IST (`2026-12-23T04:33:30Z`)
- **Runtime:** 7 ms (Beats 75.76%)
- **Memory:** 42.60 MB (Beats 36.48%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public String countAndSay(int a) {
        String b = "1";
        for (int c = 1; c < a; c++) {
            StringBuilder d = new StringBuilder();
            int e = 0;
            while (e < b.length()) {
                char f = b.charAt(e);
                int g = 0;
                while (e < b.length() && b.charAt(e) == f) {
                    e++;
                    g++;
                }
                d.append(g).append(f);
            }
            b = d.toString();
        }
        return b;
    }
}
```

## Explanation

### Approach: Iterative Run-Length Encoding with `StringBuilder`
Start with the base term `b = "1"` and iteratively build each subsequent term up to `a` by grouping maximal runs of identical consecutive characters. For each run of character `f` with count `g`, append `g` followed by `f` into a fresh `StringBuilder` `d`, then replace `b` with `d.toString()`.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Input 1-indexed sequence term number (`n`) |
| `b` | Current term string (initialized to `"1"`) |
| `c` | Outer iteration counter generating terms `2` through `a` |
| `d` | `StringBuilder` constructing the next encoded term |
| `e` | Scan index traversing characters of `b` |
| `f` | Character of the current contiguous run (`b.charAt(e)`) |
| `g` | Count of consecutive occurrences of `f` |

### Step-by-Step Walkthrough
1. Initialize `b = "1"` (term 1).
2. Repeat `a - 1` times (`for (int c = 1; c < a; c++)`):
   - Allocate `StringBuilder d` and reset index `e = 0`.
   - While `e < b.length()`:
     - Record run character `f = b.charAt(e)` and count `g = 0`.
     - Advance `e` and increment `g` while `e < b.length() && b.charAt(e) == f`.
     - Append `g` then `f` to `d`.
   - Update `b = d.toString()`.
3. Return `b`.

### Edge Cases
- **Base case (`a = 1`):** outer loop does not execute, returning `"1"`.
- **Small terms (`a = 2, 3, 4`):** yields `"11"`, `"21"`, `"1211"`.
- **Upper bound (`a = 30`):** iterative `StringBuilder` avoids recursion stack overhead and quadratic string concatenation.

### Complexity Analysis
- **Time Complexity:** $O(L)$ — where $L$ is the total number of characters generated across terms $1 \dots n$ (each character is read once when encoding the next term).
- **Space Complexity:** $O(L_n)$ — stores the current term and the `StringBuilder` buffer for the final term of length $L_n$.
