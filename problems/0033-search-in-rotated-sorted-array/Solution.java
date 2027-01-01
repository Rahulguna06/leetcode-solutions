class Solution {
    public int search(int[] a, int b) {
        int c = 0;
        int d = a.length - 1;
        while (c <= d) {
            int e = c + (d - c) / 2;
            if (a[e] == b) {
                return e;
            }
            if (a[c] <= a[e]) {
                if (a[c] <= b && b < a[e]) {
                    d = e - 1;
                } else {
                    c = e + 1;
                }
            } else {
                if (a[e] < b && b <= a[d]) {
                    c = e + 1;
                } else {
                    d = e - 1;
                }
            }
        }
        return -1;
    }
}
