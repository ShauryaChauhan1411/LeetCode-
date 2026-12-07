class Solution {
    public int minimumBuckets(String hamsters) {
        ArrayList<Integer> pos=new ArrayList<>();
        if((hamsters.length()==1&&hamsters.charAt(0)=='H')||(hamsters.charAt(0)=='H'&&hamsters.charAt(1)=='H')||(hamsters.charAt(hamsters.length()-1)=='H'&&hamsters.charAt(hamsters.length()-2)=='H'))
        return -1;
        for(int i=0;i<hamsters.length();i++){
            if(i<hamsters.length()-2){
                if(hamsters.charAt(i)=='H'&&hamsters.charAt(i+1)=='H'&&hamsters.charAt(i+2)=='H')
                return -1;
            }
            if(hamsters.charAt(i)=='H')
            pos.add(i);
        }
        int ans=0;
        for(int i=0;i<pos.size()-1;i++){
            if(pos.get(i+1)-pos.get(i)==2){
                pos.remove(i);
                pos.remove(i);
                i--;
                ans++;
            }
        }
        return ans+pos.size();
    }
}