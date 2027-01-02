class Solution {
    public void setZeroes(int[][] a) {
        int b = a.length;
        int c = a[0].length;
        boolean d = false;
        boolean e = false;
        for (int f = 0; f < b; f++) {
            if (a[f][0] == 0) {
                e = true;
                break;
            }
        }
        for (int g = 0; g < c; g++) {
            if (a[0][g] == 0) {
                d = true;
                break;
            }
        }
        for (int f = 1; f < b; f++) {
            for (int g = 1; g < c; g++) {
                if (a[f][g] == 0) {
                    a[f][0] = 0;
                    a[0][g] = 0;
                }
            }
        }
        for (int f = 1; f < b; f++) {
            for (int g = 1; g < c; g++) {
                if (a[f][0] == 0 || a[0][g] == 0) {
                    a[f][g] = 0;
                }
            }
        }
        if (e) {
            for (int f = 0; f < b; f++) {
                a[f][0] = 0;
            }
        }
        if (d) {
            for (int g = 0; g < c; g++) {
                a[0][g] = 0;
            }
        }
    }
}
