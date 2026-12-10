class Solution {

    private boolean isPalindrome(String s, int low, int high){
        while(low <= high){
            if(s.charAt(low) != s.charAt(high)) return false;
            low++; high--;
        }
        return true;
    }
    public int countSubstrings(String s) {
        int ans  = 0;

        for(int i = 0 ; i < s.length() ; i++){
            for(int j = i ; j < s.length() ; j++){
                if(isPalindrome(s,i,j)) ans++;
            }
        }

        return ans;
    }
}