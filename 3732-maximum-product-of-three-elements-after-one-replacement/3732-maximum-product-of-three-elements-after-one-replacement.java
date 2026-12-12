class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length; int min = Integer.MIN_VALUE;

        long max1 = min, max2 = min;

        for(int num : nums){
            int m = Math.abs(num);
            if(m > max1){max2 = max1; max1 = m;}
            else if(m > max2){ max2 = m;}
        }

        return 100000L*max1*max2;

        // for(int i = 0 ; i < n ; i++){
        //     int x = Math.abs(nums[i]);
        //     if(x > max1){
        //         max3 = max2; max2 = max1; max1 = x;
        //     }
        //     else if( x > max2){
        //         max3 = max2 ; max2 = x;
        //     }
        //     else if(x > max3){
        //         max3 = x;
        //     }
        // }

        // if((max1 == 0 && max2 == 0) || (max2 == 0 && max3 == 0) || (max3 ==0 && max1 == 0)) return  0;

        // long ans = max1 * max2 * max3;

        // if(ans == 0){
        //     if(max1 == 0) return (long)max2*max3*100000;
        //     else if(max2 == 0) return (long)max1*max3*100000;
        // }
        // return (long)max1*max2*100000;
    }
}