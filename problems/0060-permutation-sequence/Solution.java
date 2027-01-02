class Solution {
    public String getPermutation(int n, int k) {
        List<Integer> l = new ArrayList<>();
        int f = 1;
        for (int i = 1; i <= n; i++) {
            l.add(i);
            f *= i;
        }
        k--;
        StringBuilder b = new StringBuilder();
        for (int i = n; i >= 1; i--) {
            f /= i;
            int p = k / f;
            b.append(l.remove(p));
            k %= f;
        }
        return b.toString();
    }
}
