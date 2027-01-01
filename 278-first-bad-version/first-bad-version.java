/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        long l=0,u=n,mid=0;
        long ind=-1;
        while(l<=u){
            mid=(l+u)/2;
            if(!isBadVersion((int)mid))
            l=mid+1;
            else
            {
                u=mid-1;
                ind=mid;
            }
        }
        return (int)ind;
    }
}