class Solution {
    public boolean searchMatrix(int[][] a, int b) {
        int c = a.length;
        int d = a[0].length;
        int e = 0;
        int f = c * d - 1;
        while (e <= f) {
            int g = e + (f - e) / 2;
            int h = a[g / d][g % d];
            if (h == b) {
                return true;
            } else if (h < b) {
                e = g + 1;
            } else {
                f = g - 1;
            }
        }
        return false;
    }
}
