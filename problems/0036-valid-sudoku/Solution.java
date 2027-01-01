class Solution {
    public boolean isValidSudoku(char[][] a) {
        int[] b = new int[9];
        int[] c = new int[9];
        int[] d = new int[9];
        for (int e = 0; e < 9; e++) {
            for (int f = 0; f < 9; f++) {
                char g = a[e][f];
                if (g == '.') {
                    continue;
                }
                int h = 1 << (g - '1');
                int i = (e / 3) * 3 + (f / 3);
                if ((b[e] & h) != 0 || (c[f] & h) != 0 || (d[i] & h) != 0) {
                    return false;
                }
                b[e] |= h;
                c[f] |= h;
                d[i] |= h;
            }
        }
        return true;
    }
}
