class Solution {
    public int maxProfit(int[] nums) {
        int i = 0 , j = i+1, n = nums.length ;
        int max = 0;
    
        while(j < n){
            if(nums[j] > nums[i]) max = Math.max( max , nums[j] - nums[i]);
            else if(nums[j] < nums[i]){
                i = j;
            }         
            j++;   
        }
        return max;
    }
}