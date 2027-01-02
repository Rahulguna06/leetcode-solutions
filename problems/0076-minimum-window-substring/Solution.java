class Solution {
    public String minWindow(String a, String b) {
        int c = a.length();
        int d = b.length();
        if (c < d) {
            return "";
        }
        int[] e = new int[128];
        for (int f = 0; f < d; f++) {
            e[b.charAt(f)]++;
        }
        int g = 0;
        int h = 0;
        int i = d;
        int j = 0;
        int k = Integer.MAX_VALUE;
        char[] l = a.toCharArray();
        while (h < c) {
            if (e[l[h++]]-- > 0) {
                i--;
            }
            while (i == 0) {
                if (h - g < k) {
                    k = h - g;
                    j = g;
                }
                if (e[l[g++]]++ == 0) {
                    i++;
                }
            }
        }
        return k == Integer.MAX_VALUE ? "" : a.substring(j, j + k);
    }
}
