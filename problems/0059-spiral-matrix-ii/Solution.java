class Solution {
    public int[][] generateMatrix(int n) {
        int[][] a = new int[n][n];
        int t = 0;
        int b = n - 1;
        int l = 0;
        int r = n - 1;
        int v = 1;
        while (t <= b && l <= r) {
            for (int j = l; j <= r; j++) {
                a[t][j] = v++;
            }
            t++;
            for (int i = t; i <= b; i++) {
                a[i][r] = v++;
            }
            r--;
            if (t <= b) {
                for (int j = r; j >= l; j--) {
                    a[b][j] = v++;
                }
                b--;
            }
            if (l <= r) {
                for (int i = b; i >= t; i--) {
                    a[i][l] = v++;
                }
                l++;
            }
        }
        return a;
    }
}
