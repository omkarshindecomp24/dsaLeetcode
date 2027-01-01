/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int l = 1;
        int h = n;
        int mid = 0;
        while (l <= h) {
            mid = l + (h - l) / 2;

            boolean curr = isBadVersion(mid);
            boolean prev = isBadVersion(mid - 1);
            if (mid == 1)
                return curr ? mid : 2;
            // System.out.println(mid);
            if (curr && !prev) {
                return mid;
            } else if (curr && prev) {

                h = mid - 1;
            } else if (!curr && !prev) {
                l = mid + 1;
            }
        }
        return n;

    }
}