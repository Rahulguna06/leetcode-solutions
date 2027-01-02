class Solution {
    public String addBinary(String a, String b) {
        int i = a.length() - 1;
        int j = b.length() - 1;
        int c = 0;
        StringBuilder r = new StringBuilder();
        while (i >= 0 || j >= 0 || c > 0) {
            int s = c;
            if (i >= 0) {
                s += a.charAt(i--) - '0';
            }
            if (j >= 0) {
                s += b.charAt(j--) - '0';
            }
            r.append((char) ('0' + (s & 1)));
            c = s >> 1;
        }
        return r.reverse().toString();
    }
}
