class Solution {
    public int removeElement(int[] a, int b) {
        int c = 0;
        for (int d = 0; d < a.length; d++) {
            if (a[d] != b) {
                a[c++] = a[d];
            }
        }
        return c;
    }
}
