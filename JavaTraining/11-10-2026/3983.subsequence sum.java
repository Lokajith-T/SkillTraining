class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }

        int[] pref = new int[n];
        int p = 0;
        for (int i = 0; i < n; i++) {
            while (p < m && t.charAt(p) != s.charAt(i)) {
                p++;
            }
            pref[i] = p;
            if (p < m) {
                p++;
            }
        }
        if (pref[n - 1] < m) {
…1; i >= 0; i--) {
            while (q >= 0 && t.charAt(q) != s.charAt(i)) {
                q--;
            }
            suff[i] = q;
            if (q >= 0) {
                q--;
            }
        }

        for (int i = 0; i < n; i++) {
            int left = (i == 0) ? -1 : pref[i - 1];
            int right = (i == n - 1) ? m : suff[i + 1];
            if (left < m && right >= 0 && left + 1 < right) {
                return true;
            }
        }

        return false;
    }
}
