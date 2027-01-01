class Solution {
    public int missingNumber(int[] nums) {
        int bitOperator = 0;
        for(int num = 1; num <= nums.length ; num++){
            bitOperator ^= num;
        }

        for(int num : nums){
            bitOperator ^= num;
        }
        return bitOperator;

        // int n = nums.length;
        // int sum = 0;
        // int exactsum = (n*(n+1))/2;

        // for(int num : nums){
        //     sum += num;
        // }
        // return exactsum - sum;

    }
}