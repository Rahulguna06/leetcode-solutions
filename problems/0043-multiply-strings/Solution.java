class Solution {
    public String multiply(String a, String b) {
        if (a.equals("0") || b.equals("0")) {
            return "0";
        }
        int c = a.length();
        int d = b.length();
        int[] e = new int[c + d];
        for (int f = c - 1; f >= 0; f--) {
            for (int g = d - 1; g >= 0; g--) {
                int h = (a.charAt(f) - '0') * (b.charAt(g) - '0');
                int i = h + e[f + g + 1];
                e[f + g + 1] = i % 10;
                e[f + g] += i / 10;
            }
        }
        StringBuilder j = new StringBuilder();
        for (int k : e) {
            if (j.length() > 0 || k != 0) {
                j.append(k);
            }
        }
        return j.length() == 0 ? "0" : j.toString();
    }
}
