class Solution {
    public void sortColors(int[] nums) {
        int low = 0 , mid = 0, high = nums.length - 1;
        while(mid <= high){
            if(nums[mid] == 0){
                int temp = nums[mid];
                nums[mid] = nums[low];
                nums[low] = temp;
                mid++; low++;
            }
            else if(nums[mid] == 1 ){ mid++ ;}
            else{
                int temp = nums[mid];
                nums[mid] = nums[high];
                nums[high] = temp;
                high--;
            }
        }

        // int n = nums.length;
        // int z = 0, o = 0, t = 0;
        // int idx = 0;
        // for(int i = 0 ; i < n ; i++){
        //     if(nums[i] == 0) z++;
        //     else if(nums[i] == 1) o++;
        //     else t++;
        // }

        // while(z > 0){ nums[idx++] = 0; z--;}
        // while(o > 0){ nums[idx++] = 1; o--;}
        // while(t > 0){ nums[idx++] = 2; t--;}
    }
}