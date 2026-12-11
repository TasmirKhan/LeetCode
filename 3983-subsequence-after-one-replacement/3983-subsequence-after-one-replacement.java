class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int m = s.length();
        int n = t.length();

        int i0 = 0; // Without replacement
        int i1 = 0; // With at most one replacement

        int j = 0;

        while(i1 < m && j < n) {

            // State 1: Try matching normally
            if(s.charAt(i1) == t.charAt(j)) {
                i1++;
            }

            // Reserve one position for replacement
            i1 = Math.max(i1, i0 + 1);

            // State 2: Match without replacement
            if(s.charAt(i0) == t.charAt(j)) {
                i0++;
            }

            j++;
        }

        return i1 == m;
    
    //    int i = 0 , j = 0;
    //    while(i < s.length() && j < t.length()){
    //     if(s.charAt(i) == t.charAt(j)) i++;
    //     j++;
    //    }

    //    return i == s.length() || i == s.length()-1;
    }
}