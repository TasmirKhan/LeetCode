class Solution {
    public int removeDuplicates(int[] nums) {
        int idx = 0;
        int n = nums.length;
        for(int i = 0 ; i<n-1 ; i++){
            if(nums[i] != nums[i+1]){nums[idx++] = nums[i];}
        }
        nums[idx++] = nums[n-1];

        return idx;
    }
}