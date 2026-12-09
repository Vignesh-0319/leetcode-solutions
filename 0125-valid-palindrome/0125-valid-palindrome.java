class Solution {
    public boolean isPalindrome(String s) {
        int l = s.length()-1;
        s=s.toLowerCase();
        for(int i=0; i<=l; i++){
            if((s.charAt(i)>'z'||s.charAt(i)<'a')&&(s.charAt(i)<'0'||s.charAt(i)>'9')) continue;
            if((s.charAt(l)>'z'||s.charAt(l)<'a')&&(s.charAt(l)<'0'||s.charAt(l)>'9')){
                l--;
                i--;
                continue;
            }
            if(s.charAt(i)!=s.charAt(l)) return false;
            l--;
        }
        return true;
    }
}