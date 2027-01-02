class Solution {
    public String simplifyPath(String a) {
        String[] b = a.split("/");
        Deque<String> c = new ArrayDeque<>();
        for (String d : b) {
            if (d.isEmpty() || d.equals(".")) {
                continue;
            }
            if (d.equals("..")) {
                if (!c.isEmpty()) {
                    c.pollLast();
                }
            } else {
                c.addLast(d);
            }
        }
        StringBuilder e = new StringBuilder();
        while (!c.isEmpty()) {
            e.append('/').append(c.pollFirst());
        }
        return e.length() == 0 ? "/" : e.toString();
    }
}
