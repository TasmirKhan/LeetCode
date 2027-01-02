class Solution {
    public int secondHighest(String s) {
        int a = -1; 
        int b = -1;
        int n = s.length();
        for(int i = n-1; i >= 0 ; i--){
            if(Character.isDigit(s.charAt(i))){
               int x = s.charAt(i) - '0';
               if(x > a){ b = a; a = x;}
               if(x > b && x != a){b = x; }
               
            }
        }
        if(a!= b) return b;
        return -1;
    }
}