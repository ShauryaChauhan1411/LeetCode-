class Solution {
    public String replaceDigits(String s) {
        String ans="";
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(s.charAt(i))){
                ans+=(char)((int)s.charAt(i-1)+ch-'0');
            }
            else
            ans+=s.charAt(i);
        }
        return ans;
    }
}