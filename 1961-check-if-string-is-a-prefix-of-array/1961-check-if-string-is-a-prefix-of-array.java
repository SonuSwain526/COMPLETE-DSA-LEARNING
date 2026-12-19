class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = words.length;
        int x = 0;
        for (int i = 0; i < n; i++) {
            if (x == s.length()) return true;
            if (x + words[i].length() > s.length()) return false;
            if (!words[i].equals(s.substring(x, x + words[i].length()))) return false;
            x += words[i].length();
        }
        // StringBuilder sb = new StringBuilder();
        // for (String x: words) sb.append(x);
        // return sb.toString().substring(0, s.length()).equals(s);
        return x == s.length();
    }
}