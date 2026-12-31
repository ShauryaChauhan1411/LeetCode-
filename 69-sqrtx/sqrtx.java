class Solution {
    public int mySqrt(int x) {
        long s=0,l=0,u=x/2;
        if(x==1)
        return 1;
        while(l<=u){
            long mid=(l+u)/2;
            if(mid*mid==x)
            return (int)mid;
            else if(mid*mid<x){
                s=mid;
                l=mid+1;
            }
            else
            u=mid-1;
        }
        return (int)s;
    }
}