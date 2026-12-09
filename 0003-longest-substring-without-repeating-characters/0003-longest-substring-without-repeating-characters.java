class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s.length() == 0 ) return 0;
        boolean[] x = new boolean[128];
        int max = 0;
        int n = s.length();
        int i = 0 , j = i+1;
        x[s.charAt(i)] = true;

        while( j < n){
            if(!x[s.charAt(j)]){
                x[s.charAt(j)] = true;
            }
            else{
                max = Math.max(max, j-i);
                while(i <  j && x[s.charAt(j)]){
                    x[s.charAt(i)] = false; i++;
                }
                x[s.charAt(j)] = true;
            }
            j++;
        }

        return Math.max(max, j-i);

    }
}