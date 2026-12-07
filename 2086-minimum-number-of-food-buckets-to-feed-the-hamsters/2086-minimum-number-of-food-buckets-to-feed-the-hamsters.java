class Solution {
    public int minimumBuckets(String hamsters) {
        char[] ch = hamsters.toCharArray();
        int ans = 0;
        int n = ch.length;

        if (n >= 2) {
            if ((ch[0] == 'H' && ch[1] == 'H') || (ch[n - 1] == 'H' && ch[n - 2] == 'H')) return -1;
        }
        if (n == 1) {
            if (ch[0] == 'H') return -1;
            else return 0;
        }

        for (int i = 1; i < n; i++){
            if (i + 2 < n) {
                if (ch[i] == 'H' && ch[i + 1] == 'H' && ch[i+2] == 'H') return -1;
            }

        }
        
        for (int i = 0; i < n; i++) {
            if (ch[i] == 'H') {
                if (i < n - 1 && ch[i + 1] == 'x') continue;
                if (i > 0 && ch[i - 1] == 'x') continue;
                if (i < n- 1) {
                    if (ch[i + 1] == 'H') ch[i - 1] = 'x';
                    else ch[i + 1] = 'x';
                }
                else {
                    ch[i - 1] = 'x';
                }
            }
        }
        for (char c: ch) if (c == 'x') ans++;
        return ans;
    }
}