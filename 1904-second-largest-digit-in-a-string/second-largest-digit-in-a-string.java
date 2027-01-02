class Solution {
    public int secondHighest(String s) {
        int []count=new int[10];
        for(int i=0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
                count[s.charAt(i)-'0']=1;
            }
        }
        int c=0;
        for(int i=9;i>=0;i--){
            if(count[i]==1){
                if(c==0){
                    c=1;
                }
                else
                return i;
            }
        }
        return -1;
    }
}