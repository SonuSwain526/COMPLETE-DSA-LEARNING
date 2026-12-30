class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> map = new HashMap<>();
        for(String cur: arr) map.put(cur, map.getOrDefault(cur, 0) + 1);
        for (String cur: arr) {
            if (map.get(cur) == 1) k--;
            if (k == 0) return cur;
        }
        return "";
    }
}