class Solution {
    public List<String> generateParenthesis(int a) {
        List<String> b = new java.util.ArrayList<>();
        go(b, new StringBuilder(), 0, 0, a);
        return b;
    }

    private void go(List<String> a, StringBuilder b, int c, int d, int e) {
        if (b.length() == e * 2) {
            a.add(b.toString());
            return;
        }
        if (c < e) {
            b.append('(');
            go(a, b, c + 1, d, e);
            b.deleteCharAt(b.length() - 1);
        }
        if (d < c) {
            b.append(')');
            go(a, b, c, d + 1, e);
            b.deleteCharAt(b.length() - 1);
        }
    }
}
