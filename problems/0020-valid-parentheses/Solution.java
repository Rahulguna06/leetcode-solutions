class Solution {
    public boolean isValid(String a) {
        char[] b = new char[a.length()];
        int c = 0;
        for (int d = 0; d < a.length(); d++) {
            char e = a.charAt(d);
            if (e == '(') {
                b[c++] = ')';
            } else if (e == '[') {
                b[c++] = ']';
            } else if (e == '{') {
                b[c++] = '}';
            } else if (c == 0 || b[--c] != e) {
                return false;
            }
        }
        return c == 0;
    }
}
