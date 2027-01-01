class Solution {
    public void nextPermutation(int[] a) {
        int b = a.length - 2;
        while (b >= 0 && a[b] >= a[b + 1]) {
            b--;
        }
        if (b >= 0) {
            int c = a.length - 1;
            while (a[c] <= a[b]) {
                c--;
            }
            swap(a, b, c);
        }
        rev(a, b + 1, a.length - 1);
    }

    private void swap(int[] a, int b, int c) {
        int d = a[b];
        a[b] = a[c];
        a[c] = d;
    }

    private void rev(int[] a, int b, int c) {
        while (b < c) {
            swap(a, b++, c--);
        }
    }
}
