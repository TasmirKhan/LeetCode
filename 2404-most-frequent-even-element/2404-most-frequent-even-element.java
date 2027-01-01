class Solution {
    public int mostFrequentEven(int[] nums) {
        int[] arr = new int[100001];
        int max = -1;
        boolean evenfound = false;
        for(int i = 0 ; i < nums.length ; i++){
            if(nums[i] % 2 == 0){
                evenfound = true;
                arr[nums[i]]++;
            }
            max = Math.max(max, arr[nums[i]]);
        }

        if(!evenfound) return -1;

        for(int i = 0 ; i < 100001 ; i+=2){
            if(arr[i] == max){return i;}
        }

        return -1;

        
    }
}