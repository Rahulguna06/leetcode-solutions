class Solution {
    public int[] twoSum(int[] a, int b) {
        java.util.Map<Integer, Integer> c = new java.util.HashMap<>();
        for (int d = 0; d < a.length; d++) {
            int e = b - a[d];
            if (c.containsKey(e)) {
                return new int[]{c.get(e), d};
            }
            c.put(a[d], d);
        }
        return new int[]{};
    }
}
