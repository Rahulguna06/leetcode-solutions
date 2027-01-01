class Solution {
    public int[] searchRange(int[] a, int b) {
        int c = find(a, b, true);
        if (c == -1) {
            return new int[]{-1, -1};
        }
        return new int[]{c, find(a, b, false)};
    }

    private int find(int[] a, int b, boolean c) {
        int d = 0;
        int e = a.length - 1;
        int f = -1;
        while (d <= e) {
            int g = d + (e - d) / 2;
            if (a[g] == b) {
                f = g;
                if (c) {
                    e = g - 1;
                } else {
                    d = g + 1;
                }
            } else if (a[g] < b) {
                d = g + 1;
            } else {
                e = g - 1;
            }
        }
        return f;
    }
}
