class Solution {
    public int totalNQueens(int n) {
        boolean[] c = new boolean[n];
        boolean[] d = new boolean[2 * n];
        boolean[] e = new boolean[2 * n];
        return dfs(0, n, c, d, e);
    }

    private int dfs(int i, int n, boolean[] c, boolean[] d, boolean[] e) {
        if (i == n) {
            return 1;
        }
        int s = 0;
        for (int j = 0; j < n; j++) {
            int p = i - j + n;
            int q = i + j;
            if (c[j] || d[p] || e[q]) {
                continue;
            }
            c[j] = d[p] = e[q] = true;
            s += dfs(i + 1, n, c, d, e);
            c[j] = d[p] = e[q] = false;
        }
        return s;
    }
}
