class Solution {
    public double findMedianSortedArrays(int[] a, int[] b) {
        if (a.length > b.length) {
            return findMedianSortedArrays(b, a);
        }
        int c = a.length;
        int d = b.length;
        int e = 0;
        int f = c;
        while (e <= f) {
            int g = (e + f) / 2;
            int h = (c + d + 1) / 2 - g;
            int i = (g == 0) ? Integer.MIN_VALUE : a[g - 1];
            int j = (g == c) ? Integer.MAX_VALUE : a[g];
            int k = (h == 0) ? Integer.MIN_VALUE : b[h - 1];
            int l = (h == d) ? Integer.MAX_VALUE : b[h];
            if (i <= l && k <= j) {
                if ((c + d) % 2 == 1) {
                    return Math.max(i, k);
                }
                return ((double) Math.max(i, k) + Math.min(j, l)) / 2.0;
            } else if (i > l) {
                f = g - 1;
            } else {
                e = g + 1;
            }
        }
        return 0.0;
    }
}
