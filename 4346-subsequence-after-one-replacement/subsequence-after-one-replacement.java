class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int st=-1,end=t.length(),first=-1;
        int c1=0,c2=0,ind1=0;
        if(s.length()>t.length())
        return false;
        for(int i=0;i<t.length();i++){
            if(s.charAt(ind1)==t.charAt(i)){
                if(first==-1) first=i;
                c1++;
                st=i;
                ind1++;
            }
            if(c1==s.length())
            return true;
        }
        int ind2=s.length()-1;
        for(int i=t.length()-1;i>=0;i--){
            if(s.charAt(ind2)==t.charAt(i)){
                c2++;
                end=i;
                ind2--;
            }
            if(c2==s.length())
            return true;
            if(st!=-1&&i<=st+1)
            break;
        }
    if((c1==s.length()-1&&st<t.length()-1)||(c2==s.length()-1&&end>0))
    return true;
    if(c1+c2>=s.length()&&st<end)
    return true;
    if(c1+c2<s.length()-1)
    return false;
    if(c1+c2+1==s.length()&&(end>st+1||(first!=-1&&s.charAt(c1-1)==s.charAt(c1)&&st-first>=c1)))
    return true;
    s = new StringBuilder(s).reverse().toString();
    t = new StringBuilder(t).reverse().toString();
    st=-1;
    end=t.length();
    first=-1;
    c1=0;
    c2=0;
    ind1=0;
        if(s.length()>t.length())
        return false;
        for(int i=0;i<t.length();i++){
            if(s.charAt(ind1)==t.charAt(i)){
                if(first==-1) first=i;
                c1++;
                st=i;
                ind1++;
            }
            if(c1==s.length())
            return true;
        }
    ind2=s.length()-1;
        for(int i=t.length()-1;i>=0;i--){
            if(s.charAt(ind2)==t.charAt(i)){
                c2++;
                end=i;
                ind2--;
            }
            if(c2==s.length())
            return true;
            if(st!=-1&&i<=st+1)
            break;
        }
    if((c1==s.length()-1&&st<t.length()-1)||(c2==s.length()-1&&end>0))
    return true;
    if(c1+c2>=s.length()&&st<end)
    return true;
    if(c1+c2<s.length()-1)
    return false;
    if(c1+c2+1==s.length()&&(end>st+1||(first!=-1&&s.charAt(c1-1)==s.charAt(c1)&&st-first>=c1)))
    return true;
    return false;
    }
}