class Solution {
    public int[] productExceptSelf(int[] nums) {
        int mult = 1;
        int zeros = 0;
        int zeropos = -1;
        int n = nums.length;

        int[] res = new int[n];

        for(int i = 0 ; i < n ; i++){
            if(nums[i] == 0){
                zeros++;
                zeropos = i;
                if(zeros == 2){ return res;}
            } 
            else{
                mult *= nums[i];
            }
        }
        if(zeropos != -1){
            res[zeropos] = mult;
            return res;
        }
        
        for(int i = 0 ; i < n ; i++){
                res[i] = mult/nums[i];
        }

        return res;
    }
}