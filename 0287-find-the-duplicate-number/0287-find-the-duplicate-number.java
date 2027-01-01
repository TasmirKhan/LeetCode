class Solution {
    public int findDuplicate(int[] nums) {
        // using floyd warshall's cycle detection algorithm
        int slow = 0, fast = 0;
        do{
            slow = nums[slow];
            fast = nums[nums[fast]];
        }while(slow != fast);

        slow = 0;
        while(slow != fast){
            slow = nums[slow];
            fast = nums[fast];
        }
        return slow;


        // using extra space of O(n) 
        // int n = nums.length;
        // boolean[] arr = new boolean[n+1];
        // for(int i = 0 ; i < nums.length; i++){
        //     if(arr[nums[i]]) return nums[i];
        //     arr[nums[i]] = true;
        // }
        // return -1;
    }
}