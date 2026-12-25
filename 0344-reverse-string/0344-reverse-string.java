class Solution {
    public void reverseString(char[] s) {
        List<Character> list=new ArrayList<>();

        for(int i=s.length-1; i>=0; i--){
            list.add(s[i]);            
        }
        for (int i = 0; i < s.length; i++) {
            s[i] = list.get(i);
        }
    }
}