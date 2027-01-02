# 71. Simplify Path

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Split path by `/` and normalize directory segments using an `ArrayDeque`
- **Problem Link:** https://leetcode.com/problems/simplify-path/
- **Submission:** [#2229256242](https://leetcode.com/problems/simplify-path/submissions/2229256242/) — Accepted (`265 / 265 testcases passed`)
- **Solved At:** Jan 01, 2027 11:47
- **Runtime:** 4 ms (Beats 96.41%)
- **Memory:** 44.72 MB (Beats 21.95%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public String simplifyPath(String a) {
        String[] b = a.split("/");
        Deque<String> c = new ArrayDeque<>();
        for (String d : b) {
            if (d.isEmpty() || d.equals(".")) {
                continue;
            }
            if (d.equals("..")) {
                if (!c.isEmpty()) {
                    c.pollLast();
                }
            } else {
                c.addLast(d);
            }
        }
        StringBuilder e = new StringBuilder();
        while (!c.isEmpty()) {
            e.append('/').append(c.pollFirst());
        }
        return e.length() == 0 ? "/" : e.toString();
    }
}
```

## Explanation

### Approach: Deque-Based Path Normalization

Split the input string on `"/"`. Skip empty tokens (from repeated or leading/trailing slashes) and `"."` (current directory). On `".."`, pop the last valid directory if the deque is non-empty. Push every other segment onto the back. Finally rebuild the canonical path from front to back, prefixed with `'/'`, returning `"/"` if empty.

### Variable Mapping

| Variable | Meaning |
| --- | --- |
| `a` | Input Unix-style absolute path |
| `b` | Array of slash-delimited path segments |
| `c` | `ArrayDeque` holding active directory names |
| `d` | Current segment token |
| `e` | `StringBuilder` constructing the canonical path |

### Step-by-Step Walkthrough

For `a = "/home/user/Documents/../Pictures"`:

- `b = ["", "home", "user", "Documents", "..", "Pictures"]`
- Push `home`, `user`, `Documents`.
- `".."` pops `Documents`.
- Push `Pictures`.
- Joins into `"/home/user/Pictures"`.

### Edge Cases

- `"/../"`: popping an empty deque is safely skipped; returns `"/"`.
- `"/.../a/../b/c/../d/./"`: `"..."` is treated as a regular directory name; returns `"/.../b/d"`.

### Complexity Analysis

- **Time Complexity:** $O(n)$ — splits the string and processes each character/token a constant number of times.
- **Space Complexity:** $O(n)$ — stores segments in `b`, deque `c`, and output builder `e`.
