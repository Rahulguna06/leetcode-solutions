class Solution {
    public int minDistance(String a, String b) {
        int c = a.length();
        int d = b.length();
        int[] e = new int[d + 1];
        for (int f = 0; f <= d; f++) {
            e[f] = f;
        }
        for (int f = 1; f <= c; f++) {
            int g = e[0];
            e[0] = f;
            for (int h = 1; h <= d; h++) {
                int i = e[h];
                if (a.charAt(f - 1) == b.charAt(h - 1)) {
                    e[h] = g;
                } else {
                    e[h] = 1 + Math.min(g, Math.min(e[h], e[h - 1]));
                }
                g = i;
            }
        }
        return e[d];
    }
}
