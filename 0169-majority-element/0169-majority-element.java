class Solution {
    public int majorityElement(int[] nums) {
        int i = 0 , n = nums.length;
        int curr = -1;
        int currval = 0;
        while(i < n){
            if(currval == 0){
                curr = nums[i];
                currval += 1;
            }
            else if(curr == nums[i]){
                currval += 1;
            }
            else{
                currval -= 1;
            }
            i++;
        }
        return curr;
    }
}