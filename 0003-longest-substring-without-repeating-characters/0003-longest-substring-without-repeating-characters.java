class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        char[] sc = s.toCharArray();
        int ans = 0; 
        int cur = 0;
        int l = 0, r = 0;
        while (l < s.length() && r < s.length()) {
            while (map.getOrDefault(sc[r], 0) >= 1) {
                map.put(sc[l], map.get(sc[l]) - 1);
                l++;
            }
            int size = r - l + 1;
            ans = Math.max(size, ans);
            map.put(sc[r], 1);
            r++;
        }
        return ans;
    }
}