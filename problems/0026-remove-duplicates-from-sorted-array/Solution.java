class Solution {
    public int removeDuplicates(int[] a) {
        if (a.length == 0) {
            return 0;
        }
        int b = 1;
        for (int c = 1; c < a.length; c++) {
            if (a[c] != a[c - 1]) {
                a[b++] = a[c];
            }
        }
        return b;
    }
}
