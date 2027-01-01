class Solution {
    public int minOperations(int[] nums, int k) {
        // we can sort it but it will create the worst case scnario of nlogn
        // and in this solution we used linear search which do it in O(n)
        int cnt = 0;
        for(int i = 0 ; i < nums.length; i++){
            if(nums[i] < k ) cnt++;
        }
        return cnt;
    }
}