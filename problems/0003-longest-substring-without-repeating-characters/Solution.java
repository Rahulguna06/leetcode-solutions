class Solution {
    public int lengthOfLongestSubstring(String a) {
        int[] b = new int[128];
        int c = 0;
        int d = 0;
        for (int e = 0; e < a.length(); e++) {
            char f = a.charAt(e);
            c = Math.max(c, b[f]);
            d = Math.max(d, e - c + 1);
            b[f] = e + 1;
        }
        return d;
    }
}
