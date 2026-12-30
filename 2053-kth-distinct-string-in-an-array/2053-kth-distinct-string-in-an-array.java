class Solution {
    public String kthDistinct(String[] nums, int k) {
        HashMap<String, Integer> map = new HashMap<>();
        int n = nums.length;

        for(String c : nums){
            map.put(c, map.getOrDefault(c,0) + 1);
        }

        for(int i = 0 ; i < n ; i++){
            if(map.get(nums[i]) == 1){
                k--;
                if(k == 0) return nums[i];
            }
        }

        return "";

        // for(String c : nums){
        //     map.put(c, map.getOrDefault(c,0) + 1);
        // }
        // Set<String> set = new HashSet<>();
        // for(int i = 0 ; i < n; i++){
        //     if(map.get(nums[i]) == 1) set.add(nums[i]);
        // }

        // String ans = "";
        // for(int i = 0 ; i < n && k > 0 ; i++ ){
        //     if(set.contains(nums[i])){ k--; ans = nums[i]; }
        // }

        // if(k == 0) return ans;
        // return "";

    }
}