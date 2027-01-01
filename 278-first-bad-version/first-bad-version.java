/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int l=1;
        int h=n;
        int mid=0;
        while(l<=h){
            mid=l+(h-l)/2;
            System.out.println(mid);
            if(isBadVersion(mid) && !isBadVersion(mid-1) ){
                return mid;
            }else if(isBadVersion(mid) && isBadVersion(mid-1) ){
              
              h=mid-1;
        }else if(!isBadVersion(mid) && !isBadVersion(mid-1) ){
            l=mid+1;
        }
    }
    return n;


    }
}