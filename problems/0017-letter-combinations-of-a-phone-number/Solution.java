class Solution {
    public List<String> letterCombinations(String a) {
        List<String> b = new java.util.ArrayList<>();
        if (a == null || a.length() == 0) {
            return b;
        }
        String[] c = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
        go(a, 0, c, new StringBuilder(), b);
        return b;
    }

    private void go(String a, int b, String[] c, StringBuilder d, List<String> e) {
        if (b == a.length()) {
            e.add(d.toString());
            return;
        }
        String f = c[a.charAt(b) - '0'];
        for (int g = 0; g < f.length(); g++) {
            d.append(f.charAt(g));
            go(a, b + 1, c, d, e);
            d.deleteCharAt(d.length() - 1);
        }
    }
}
