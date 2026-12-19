class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int c=0;
        for(int i=0;i<words.length;i++){
            String str=words[i];
            for(int j=0;j<str.length();j++){
                if(c>=s.length())
                return false;
                if(str.charAt(j)!=s.charAt(c++))
                return false;
            }
            if(c==s.length())
            return true;
        }
        return false;
    }
}