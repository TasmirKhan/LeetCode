class Solution {

    private boolean isPalindrome(String s, int i , int j){
        while(i <= j){
            if(s.charAt(i) != s.charAt(j)) return false;
            i++; j--;
        }
        return true;
    }
    public String longestPalindrome(String s) {
       // Brute force Approach
       String ans = "";
       for(int i = 0 ; i < s.length() ; i++){
        for(int j = i ; j < s.length() ; j++){
            if(isPalindrome(s,i,j) && j-i+1 > ans.length()){
                    ans = s.substring(i,j+1);  // here     
            }
        }
       }
       return ans;
    }
}