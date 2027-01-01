class Solution {
    public int mostFrequentEven(int[] nums) {

        // HashMap approach.
        HashMap<Integer,Integer> map = new HashMap<>();
        boolean evenFound = false;
        int max = 0;
        for(int n : nums){
           if(n%2 == 0){
            evenFound = true;
            map.put(n, map.getOrDefault(n,0) + 1);
            max = Math.max(max, map.get(n));
           }
        }

        if(!evenFound) return -1;
        int ans = Integer.MAX_VALUE;
        for(Map.Entry<Integer,Integer> entry : map.entrySet()){
            int key = entry.getKey();
            int value = entry.getValue();

            if(value == max){
                if(key < ans){ ans = key ;}
            }
        }

        return ans;






        // Optimal Solution (Trade off memory for time.)
        // int[] arr = new int[100001];
        // int max = -1;
        // boolean evenfound = false;
        // for(int i = 0 ; i < nums.length ; i++){
        //     if(nums[i] % 2 == 0){
        //         evenfound = true;
        //         arr[nums[i]]++;
        //     }
        //     max = Math.max(max, arr[nums[i]]);
        // }

        // if(!evenfound) return -1;

        // for(int i = 0 ; i < 100001 ; i+=2){
        //     if(arr[i] == max){return i;}
        // }

        // return -1;

        
    }
}