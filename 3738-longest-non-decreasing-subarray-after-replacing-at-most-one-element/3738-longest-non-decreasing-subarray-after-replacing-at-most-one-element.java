class Solution {
    public int longestSubarray(int[] nums) {
         int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        Arrays.fill(left, 1);
        Arrays.fill(right, 1);
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            }
        }

        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        int ans = 1;
        for (int x : left) {
            ans = Math.max(ans, x);
        }

        for (int i = 0; i < n; i++) {

            int a = (i > 0) ? left[i - 1] : 0;
            int b = (i < n - 1) ? right[i + 1] : 0;

            if (i > 0 && i < n - 1 && nums[i - 1] > nums[i + 1]) {
                ans = Math.max(ans, Math.max(a + 1, b + 1));

            } else {
                ans = Math.max(ans, a + b + 1);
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