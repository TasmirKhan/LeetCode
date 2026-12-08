class Solution {
    public int minimumAverageDifference(int[] nums) {
        long total = 0;
        long curr = 0;
        long min = Integer.MAX_VALUE;
        int res = 0;

        for(int i : nums){
            total += i;
        }

        int n = nums.length;
        for(int i = 0 ; i < nums.length ; i++){
            curr += nums[i];
            total -= nums[i];

            long leftAvg = curr/(i+1);
            long rightAvg = 0;

            if(n-i-1 > 0){
                rightAvg = total/(n-i-1);
            }

            long abs = Math.abs( leftAvg - rightAvg);
            
            if(abs == 0) return i;
            if(abs < min){
                min = abs;
                res = i;
            }
            

        }
        return res;
    }
}