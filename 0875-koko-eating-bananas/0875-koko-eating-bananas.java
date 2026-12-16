class Solution {
    public int minEatingSpeed(int[] nums, int h) {
        int low = 1, high = 0;
        for(int num : nums){
            high = Math.max(num, high);
        }

        while(low <= high){ // to be updated later
            int mid = low+(high - low)/2;
            long hours = 0;
          for(int num : nums){
            hours += (num + mid - 1L)/ mid;
          }

          if(hours <= h){
            high = mid - 1;
          }
          else{ low = mid + 1; }
        }

        return low;
    }
    
}