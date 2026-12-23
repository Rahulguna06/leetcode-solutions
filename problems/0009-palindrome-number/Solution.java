class Solution {
    public boolean isPalindrome(int a) {
        if (a < 0 || (a % 10 == 0 && a != 0)) {
            return false;
        }
        int b = 0;
        while (a > b) {
            b = b * 10 + a % 10;
            a /= 10;
        }
        return a == b || a == b / 10;
    }
}
