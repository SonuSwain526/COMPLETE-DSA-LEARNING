class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, Integer> map = new HashMap<>();
        List<List<String>> list = new ArrayList<>();

        for (String curr: strs) {
            char[] arr = curr.toCharArray();
            
            Arrays.sort(arr);

            String cur = new String(arr);
            if (map.getOrDefault(cur, -1) == -1) {
                map.put(cur, map.size());
                list.add(new ArrayList<>());
                list.get(list.size() - 1).add(curr);
            }else {
                list.get(map.get(cur)).add(curr);
            }
        }
        return list;
    }
}