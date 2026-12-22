class Solution {
    public boolean rotateString(String s, String goal) {
        if(s.length()!=goal.length()){
            return false;
        }
        StringBuilder original=new StringBuilder(s);
        int i=0;
        int n=s.length();
        while(i<n){
            if(original.toString().equals(goal)){
                return true;
            }else{
                char ch=original.charAt(0);
                original.deleteCharAt(0);
                original.append(ch);
            }
            i++;

        }return false;

    }
}