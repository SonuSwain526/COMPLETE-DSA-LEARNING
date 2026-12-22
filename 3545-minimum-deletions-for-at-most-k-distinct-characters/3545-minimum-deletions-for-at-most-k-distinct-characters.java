class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();
        PriorityQueue<Pair<Character, Integer>> pq = new PriorityQueue<>(
            (a, b) -> a.getValue() - b.getValue()
        );

        for (char c: s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for (Map.Entry<Character, Integer> x: map.entrySet()) {
            pq.add(new Pair<>(x.getKey(), x.getValue()));
        }
        int ans = 0;
        while (pq.size() > k) {
            Pair<Character, Integer> cur = pq.poll();
            ans += cur.getValue();
        }
        return ans;
    }
}