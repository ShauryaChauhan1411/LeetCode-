class Solution {
    public boolean canAliceWin(int n) {
        int num=10,t=-1;
        while(n>=0){
            n-=num;
            t*=-1;
            num--;
        }
        if(t==-1)
        return true;
        return false;
    }
}