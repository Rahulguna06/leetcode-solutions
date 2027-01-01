class Solution {
    public void rotate(int[][] a) {
        int b = a.length;
        for (int c = 0; c < b; c++) {
            for (int d = c + 1; d < b; d++) {
                int e = a[c][d];
                a[c][d] = a[d][c];
                a[d][c] = e;
            }
        }
        for (int f = 0; f < b; f++) {
            int g = 0;
            int h = b - 1;
            while (g < h) {
                int i = a[f][g];
                a[f][g] = a[f][h];
                a[f][h] = i;
                g++;
                h--;
            }
        }
    }
}
