class Solution {
    public String sortString(String s) {
        int[] count = new int[26];
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }

        StringBuilder res = new StringBuilder();
        while (res.length() < s.length()) {
            // Steps 1-3: Pick smallest to largest ('a' to 'z')
            for (int i = 0; i < 26; i++) {
                if (count[i] > 0) {
                    res.append((char) (i + 'a'));
                    count[i]--;
                }
            }
            // Steps 4-6: Pick largest to smallest ('z' to 'a')
            for (int i = 25; i >= 0; i--) {
                if (count[i] > 0) {
                    res.append((char) (i + 'a'));
                    count[i]--;
                }
            }
        }

        return res.toString();
    }
}
