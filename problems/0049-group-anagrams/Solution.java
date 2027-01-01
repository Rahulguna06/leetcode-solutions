class Solution {
    public List<List<String>> groupAnagrams(String[] a) {
        Map<String, List<String>> b = new HashMap<>();
        for (String c : a) {
            char[] d = c.toCharArray();
            Arrays.sort(d);
            String e = new String(d);
            b.computeIfAbsent(e, f -> new ArrayList<>()).add(c);
        }
        return new ArrayList<>(b.values());
    }
}
