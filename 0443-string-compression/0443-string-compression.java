class Solution {
    public int compress(char[] chars) {
        int i = 0, j = 0; int idx = 0;
        int n = chars.length;
        while( j < n ){

            while(j < n && chars[i] == chars[j]){ j++;}

            chars[idx++] = chars[i];

            if(j-i > 1){
                String x = Integer.toString(j-i);
                for(int k = 0 ; k < x.length() ; k++){
                    chars[idx++] = x.charAt(k);
                }               
            }
            i = j;
        }
        return idx;
    }
}