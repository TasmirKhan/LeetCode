class Solution {
    public long appealSum(String s) {
      
        int n = s.length();
        int[] last = new int[26];
        Arrays.fill(last, -1);

        long curr = 0;
        long total = 0;

        for (int i = 0; i < n; i++) {

            int idx = s.charAt(i) - 'a';
            curr += i - last[idx];
            last[idx] = i;

            total += curr;
        }

        return total;

        // int n = s.length();
        // long sum = 0;
        // for(int i = 0 ; i < n ; i++){
        //     Set<Character> set = new HashSet<>();
        //     for(int j = i ; j < n ; j++){
        //         set.add(s.charAt(j));
        //         sum += set.size();
        //     }
        // }
        // return sum;
    }
}