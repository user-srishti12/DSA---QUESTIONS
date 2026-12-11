class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int i = 0;
        int k = 0;

        for (int j = 0; j < t.length(); j++) {

            char ch = t.charAt(j);

            int oldI = i;
            int oldK = k;

            // Normal matching
            if (oldI < s.length() && s.charAt(oldI) == ch) {
                i++;
            }

            // Matching after replacement
            if (oldK < s.length() && s.charAt(oldK) == ch) {
                k++;
            }

            // Use the replacement at the current position
            if (oldI < s.length()) {
                k = Math.max(k, oldI + 1);
            }
        }

        return k == s.length();
    }
}