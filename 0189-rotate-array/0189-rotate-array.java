class Solution {
    public void rotate(int[] nums, int k) {
        int[] res = new int[nums.length];
        k = k%nums.length;
        int idx = 0;
        for(int i = nums.length - k; i < nums.length ; i++){
            res[idx++] = nums[i];
        }
        for(int i = 0 ; i < nums.length - k ; i++){
            res[idx++] = nums[i];
        }

        for(int i = 0 ; i < nums.length ; i++){
            nums[i] = res[i];
        }


    }
}