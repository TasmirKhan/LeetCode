class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        if(n == 0) return 0; if(n == 1) return 1;

        HashSet<Character> set = new HashSet<>();
        int i = 0, j = 1;
        set.add(s.charAt(i));
        int max = 0;
        while(j < n){
            if(set.contains(s.charAt(j))){ 
                while(set.contains(s.charAt(j))){
                    set.remove(s.charAt(i));
                    i++;
                }
            }
            set.add(s.charAt(j));
            max = Math.max(max, j-i+1);
            j++;
        }

        return max;



        // 2222222222222222. (only for letter)
        // int n = s.length();
        // if(n == 1) return 1;
        // s = s.toLowerCase();
        // boolean[] temp = new boolean[26];
        // int i = 0;
        // temp[s.charAt(i) - 'a'] = true;
        // int j = 1;
        // int max = 0;
        // while(j < n){
        //     if(temp[s.charAt(j) - 'a'] == true){
        //         while(i < n && temp[s.charAt(j) - 'a']){ temp[s.charAt(i) - 'a'] = false; i++;}
        //     }
        //     temp[s.charAt(j) - 'a'] = true;
        //     max = Math.max(max,j-i + 1);
        //     j++;
        // }

        // return max;

    }
}