/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int startInd = 1;
        int ans = 0;
        int end = n;
        while(startInd <=end){
            int mid = startInd + (end-startInd)/2;
            if(isBadVersion(mid)){
            ans = mid;
            end = mid -1;
            }
            else{
                startInd = mid+1;
            }
        }
        return ans;
    

        
    }
}
