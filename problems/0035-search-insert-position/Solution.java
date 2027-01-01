class Solution {
    public int searchInsert(int[] a, int b) {
        int c = 0;
        int d = a.length - 1;
        while (c <= d) {
            int e = c + (d - c) / 2;
            if (a[e] == b) {
                return e;
            } else if (a[e] < b) {
                c = e + 1;
            } else {
                d = e - 1;
            }
        }
        return c;
    }
}
