class Solution {
    public int romanToInt(String a) {
        int b = 0;
        int c = 0;
        for (int d = a.length() - 1; d >= 0; d--) {
            int e = val(a.charAt(d));
            if (e < c) {
                b -= e;
            } else {
                b += e;
            }
            c = e;
        }
        return b;
    }

    private int val(char a) {
        switch (a) {
            case 'I': return 1;
            case 'V': return 5;
            case 'X': return 10;
            case 'L': return 50;
            case 'C': return 100;
            case 'D': return 500;
            case 'M': return 1000;
            default: return 0;
        }
    }
}
