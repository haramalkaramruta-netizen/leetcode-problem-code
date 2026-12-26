class Solution {
    public int minimizedStringLength(String s) {
        int count = 0;
        StringBuilder str = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            if (str.indexOf(String.valueOf(s.charAt(i))) == -1) {
                str.append(s.charAt(i));
                count++;
            }
        }

        return count;
    }
}