class Solution {
    public int firstMissingPositive(int[] a) {
        int b = a.length;
        for (int c = 0; c < b; c++) {
            while (a[c] > 0 && a[c] <= b && a[a[c] - 1] != a[c]) {
                int d = a[a[c] - 1];
                a[a[c] - 1] = a[c];
                a[c] = d;
            }
        }
        for (int e = 0; e < b; e++) {
            if (a[e] != e + 1) {
                return e + 1;
            }
        }
        return b + 1;
    }
}
