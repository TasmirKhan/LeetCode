class Solution {
    public int longestSubarray(int[] nums) {
         int n = nums.length; 
        int[] left = new int[n]; 
        int[] right = new int[n]; 
        Arrays.fill(left, 1);
        Arrays.fill(right, 1);

        int maxNDec = 1; 
        for(int i=1; i<n; i++){
            if(nums[i] >= nums[i-1]){
                left[i] = left[i-1]+1;
                maxNDec = Math.max(maxNDec, left[i]);
            }
        }

        for(int i=n-2; i>=0; i--){
            if(nums[i] <= nums[i+1]){
                right[i] = right[i+1]+1;
            }
        }

        int ans = Math.min(n, maxNDec+1);

        for(int i=1; i<n-1; i++){
            if(nums[i-1] <= nums[i+1]){
                ans = Math.max(ans, left[i-1]+1+right[i+1]);
            }
        }

        return ans;
  
        // int n = nums.length;
        // if(n == 1) return 1;
        
        // int i = 0;
        // int j = i+1;
        // int mark = 0;
        // int max = 0 ;
        // while(j < n){
        //     int temp = 1;
        //     while(j < n && temp >= 0){
        //         if(nums[j] < nums[j-1]){
        //              temp--;
        //              if(temp < 0) break;
        //              nums[j] = nums[j-1];
        //              mark = j ;
        //         }
        //         max = Math.max(max, j-i+1);
        //         j++;           
        //     }

        //     i = mark + 1;
        // }
        // return max;
    }
}