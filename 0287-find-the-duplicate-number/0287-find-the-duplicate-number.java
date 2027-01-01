class Solution {
    public int findDuplicate(int[] nums) {
        int n = nums.length;
        boolean[] arr = new boolean[n+1];
        for(int i = 0 ; i < nums.length; i++){
            if(arr[nums[i]]) return nums[i];
            arr[nums[i]] = true;
        }
        return -1;
    }
}