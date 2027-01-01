/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {

         int st = 0;
         int ed = n;

         while(st < ed) {

            int mid = st + (ed - st) / 2;

            if(isBadVersion(mid)) {
                ed = mid;
            }
            else{
                st = mid+1;
            }

        }
        return st;

    }
}