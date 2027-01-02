class Solution {
    public int secondHighest(String s) {
        int x = -1, y = -1;
        for (char c: s.toCharArray()) {
            if (c >= '0' && c <= '9') {
                if (c - '0' > x) {
                    y = x;
                    x = c - '0';
                }else if (c - '0' != x) y = Math.max(y, c - '0');
            }
        }
        if (x == y) return -1;
        return y;
    }
}