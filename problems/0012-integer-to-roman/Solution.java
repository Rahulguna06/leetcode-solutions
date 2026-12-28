class Solution {
    public String intToRoman(int a) {
        int[] b = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        String[] c = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
        StringBuilder d = new StringBuilder();
        for (int e = 0; e < b.length; e++) {
            while (a >= b[e]) {
                a -= b[e];
                d.append(c[e]);
            }
        }
        return d.toString();
    }
}
