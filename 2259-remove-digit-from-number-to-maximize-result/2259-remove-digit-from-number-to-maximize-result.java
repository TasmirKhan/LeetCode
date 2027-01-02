class Solution {
    public String removeDigit(String num, char digit) {

        int idx = -1;;
        int n = num.length();
        StringBuilder sb = new StringBuilder();
        for(int i = 0 ; i < n ; i++){
            char c = num.charAt(i);
            if(c == digit){
                idx = i;
                if(i+1 < n){
                    char c2 = num.charAt(i+1);
                    if(c2 > c){ sb.append(num.substring(i+1)); return sb.toString(); }
                }
            }
            sb.append(c);           
        }

        if(idx != -1) return num.substring(0, idx) + num.substring(idx+1);
        return num;

        // Wrong method 
        // int n = number.length();
        // int i = 0;
        // int j = n - 1;
        // boolean found = false;

        // while(i < n ){
        //     if(number.charAt(i) == digit) {found = true; break;}
        //     i++;
        // }

        // if(!found) return number;

        // while(j >= 0){
        //     if(number.charAt(j) == digit) break;
        //     j--;
        // }
        
        // if(i == j){
        //     return number.substring(0,i) + number.substring(i+1);
        // }

        // String iremoved = number.substring(0,i) + number.substring(i+1);
        // String jremoved = number.substring(0,j) + number.substring(j+1);

        // double ino = Double.parseDouble(iremoved)/Math.pow(10, n-2);
        // double jno = Double.parseDouble(jremoved)/Math.pow(10,n-2);

        // if(ino > jno) return iremoved;
        // return jremoved;




    }
}