class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> r = new ArrayList<>();
        char[][] b = new char[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(b[i], '.');
        }
        boolean[] c = new boolean[n];
        boolean[] d = new boolean[2 * n];
        boolean[] e = new boolean[2 * n];
        dfs(0, n, b, c, d, e, r);
        return r;
    }

    private void dfs(int i, int n, char[][] b, boolean[] c, boolean[] d, boolean[] e, List<List<String>> r) {
        if (i == n) {
            List<String> l = new ArrayList<>();
            for (int j = 0; j < n; j++) {
                l.add(new String(b[j]));
            }
            r.add(l);
            return;
        }
        for (int j = 0; j < n; j++) {
            int p = i - j + n;
            int q = i + j;
            if (c[j] || d[p] || e[q]) {
                continue;
            }
            c[j] = d[p] = e[q] = true;
            b[i][j] = 'Q';
            dfs(i + 1, n, b, c, d, e, r);
            b[i][j] = '.';
            c[j] = d[p] = e[q] = false;
        }
    }
}
