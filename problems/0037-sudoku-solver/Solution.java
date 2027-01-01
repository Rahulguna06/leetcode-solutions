class Solution {
    public void solveSudoku(char[][] a) {
        int[] b = new int[9];
        int[] c = new int[9];
        int[] d = new int[9];
        int[] e = new int[81];
        int f = 0;
        for (int g = 0; g < 9; g++) {
            for (int h = 0; h < 9; h++) {
                if (a[g][h] == '.') {
                    e[f++] = g * 9 + h;
                } else {
                    int i = 1 << (a[g][h] - '1');
                    int j = (g / 3) * 3 + (h / 3);
                    b[g] |= i;
                    c[h] |= i;
                    d[j] |= i;
                }
            }
        }
        go(a, b, c, d, e, f, 0);
    }

    private boolean go(char[][] a, int[] b, int[] c, int[] d, int[] e, int f, int g) {
        if (g == f) {
            return true;
        }
        int h = g;
        int i = 10;
        int j = 0;
        for (int k = g; k < f; k++) {
            int l = e[k];
            int m = l / 9;
            int n = l % 9;
            int o = (m / 3) * 3 + (n / 3);
            int p = ~(b[m] | c[n] | d[o]) & 511;
            int q = Integer.bitCount(p);
            if (q < i) {
                i = q;
                h = k;
                j = p;
                if (q == 1) {
                    break;
                }
            }
        }
        if (i == 0) {
            return false;
        }
        int r = e[h];
        e[h] = e[g];
        e[g] = r;
        int s = r / 9;
        int t = r % 9;
        int u = (s / 3) * 3 + (t / 3);
        while (j != 0) {
            int v = j & -j;
            j -= v;
            int w = Integer.numberOfTrailingZeros(v);
            a[s][t] = (char) ('1' + w);
            b[s] |= v;
            c[t] |= v;
            d[u] |= v;
            if (go(a, b, c, d, e, f, g + 1)) {
                return true;
            }
            b[s] ^= v;
            c[t] ^= v;
            d[u] ^= v;
            a[s][t] = '.';
        }
        int x = e[h];
        e[h] = e[g];
        e[g] = x;
        return false;
    }
}
