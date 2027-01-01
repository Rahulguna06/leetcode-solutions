# 31. Next Permutation

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Rightmost ascent pivot swap + suffix reversal in-place
- **Problem Link:** https://leetcode.com/problems/next-permutation/
- **Submission:** [#2223006541](https://leetcode.com/problems/next-permutation/submissions/2223006541/) — Accepted (`268 / 268 testcases passed`)
- **Solved At:** Dec 23, 2026 09:58 IST (`2026-12-23T04:28:51Z`)
- **Runtime:** 1 ms (Beats 68.34%)
- **Memory:** 44.28 MB (Beats 27.20%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public void nextPermutation(int[] a) {
        int b = a.length - 2;
        while (b >= 0 && a[b] >= a[b + 1]) {
            b--;
        }
        if (b >= 0) {
            int c = a.length - 1;
            while (a[c] <= a[b]) {
                c--;
            }
            swap(a, b, c);
        }
        rev(a, b + 1, a.length - 1);
    }

    private void swap(int[] a, int b, int c) {
        int d = a[b];
        a[b] = a[c];
        a[c] = d;
    }

    private void rev(int[] a, int b, int c) {
        while (b < c) {
            swap(a, b++, c--);
        }
    }
}
```

## Explanation

### Approach: Rightmost Ascent Pivot Swap + Suffix Reversal In-Place
Scan right-to-left to find the rightmost pivot index `b` where `a[b] < a[b + 1]`, meaning the suffix after `b` is non-increasing. If such a pivot exists, scan right-to-left for the rightmost index `c` with `a[c] > a[b]` and swap `a[b]` with `a[c]`. Finally, reverse the suffix `a[b + 1 .. a.length - 1]` so it becomes ascending — producing the smallest lexicographically greater permutation in-place.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Input integer array (`nums`), modified in-place |
| `b` | Rightmost ascent pivot index in `nextPermutation`; first index / left pointer in `swap` and `rev` |
| `c` | Rightmost index with `a[c] > a[b]` in `nextPermutation`; second index / right pointer in `swap` and `rev` |
| `d` | Temporary integer holding `a[b]` during exchange in `swap` |

### Step-by-Step Walkthrough
1. Start `b = a.length - 2` and decrement while `b >= 0 && a[b] >= a[b + 1]`.
2. If `b >= 0` (array is not completely non-increasing):
   - Start `c = a.length - 1` and decrement while `a[c] <= a[b]`.
   - Call `swap(a, b, c)` so position `b` gets the smallest strictly larger value from the suffix.
3. Call `rev(a, b + 1, a.length - 1)` to reverse the still non-increasing suffix into ascending order (when `b == -1`, this reverses the entire array).

### Edge Cases
- **Entire array descending (e.g., `[3, 2, 1]`):** `b` reaches `-1`, skipping the swap and reversing the entire array to `[1, 2, 3]`.
- **Duplicate elements (e.g., `[1, 5, 1]`):** strict inequalities `>=` and `<=` avoid swapping equal values and prevent returning the same permutation.
- **Single-element array (`[1]`):** `b = -1`, and `rev(a, 0, 0)` is a no-op.

### Complexity Analysis
- **Time Complexity:** $O(n)$ — at most two backward scans and one suffix reversal across $n$ elements.
- **Space Complexity:** $O(1)$ — all swaps and reversals are performed in-place.
