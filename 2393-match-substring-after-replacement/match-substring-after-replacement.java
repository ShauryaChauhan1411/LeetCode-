class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        HashMap<Character,ArrayList<Character>> h=new HashMap<>();
        for(int i=0;i<mappings.length;i++){
            if(h.containsKey(mappings[i][0])){
                h.get(mappings[i][0]).add(mappings[i][1]);
            }
            else{
                ArrayList<Character> ar=new ArrayList<>();
                ar.add(mappings[i][1]);
                h.put(mappings[i][0],ar);
            }
        }
        int i,j;
        StringBuffer sb=new StringBuffer(s.substring(0,sub.length()));
        outer:
        for(i=0;i<=s.length()-sub.length();i++){
            inner:
            for(j=0;j<sub.length();j++){
                char ch=sb.charAt(j);
                if(sub.charAt(j)==ch)
                continue;
                if(!h.containsKey(sub.charAt(j)))
                break;
                ArrayList<Character> ls=h.get(sub.charAt(j));
                for(int k=0;k<ls.size();k++){
                    if(ls.get(k)==ch)
                    continue inner;
                }
                break;
            }
            if(j==sub.length())
            return true;
            sb.deleteCharAt(0);
            if(i!=s.length()-sub.length())
            sb.append(s.charAt(i+sub.length()));
        }
        return false;
    }
}