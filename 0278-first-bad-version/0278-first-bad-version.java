/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int low = 1 , high = n;
        while(low <= high){
            int mid = low + (high-low)/2;
            if(isBadVersion(mid)){
                high = mid - 1;
            }
            else{
                low = mid+1;
            }
        }
        return low;
        
        // constraint are too large for linear search 
        // for(int i = n-1 ; i >= 0 ; i--){
        //     if(!isBadVersion(i)){ return i+1;}
        // }
        // return n;
    }
}