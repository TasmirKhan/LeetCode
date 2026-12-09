class Solution {
    public int longestConsecutive(int[] nums) {

        Set<Integer> set = new HashSet<>();
        for(int num : nums){
            set.add(num);
        }

        int max = 0;
        int cnt = 0;
        for(int it : set){
            if(!set.contains(it - 1)){
                int num = it;
                cnt = 1;
                while(set.contains(num+1)){
                    cnt++;
                    num++;
                }
                max = Math.max(max, cnt);
            }
        }

        return max;

        // Restriction failed can lead to O(n^2);
        // Set<Integer> set = new HashSet<>();
        // Map<Integer,Integer> map = new HashMap<>();

        // for(int num : nums){set.add(num);}

        // int max = Integer.MIN_VALUE;

        // for(int i = 0 ; i < nums.length ; i++){
        //     if(map.containsKey(nums[i] - 1)){
        //         map.put(nums[i], map.get(nums[i] - 1) + 1);
        //         max = Math.max(max, map.get(nums[i]));
        //     }
        //     else{
        //         int x = nums[i];
        //         int temp = x;
        //         int cnt = 0;
        //         while(set.contains(x)){
        //             cnt++;
        //             x--;
        //         }
        //         map.put(temp, cnt);
        //         max = Math.max(max,cnt);
        //     }
        // }

        // return max;

        // Restriction failed
        // Arrays.sort(nums);
        // int n = nums.length;
        // int cnt = 1;
        // int max = 0;
        // for(int i = 1 ; i < n ; i++){
        //         if(nums[i] - nums[i-1] == 1){
        //             cnt+=1;
        //             max = Math.max(max, cnt);
        //         }
        //         else if(nums[i] - nums[i-1] == 0){continue; }
        //         else{ cnt = 1; }
        // }

        // return Math.max(max, cnt);

    }
}