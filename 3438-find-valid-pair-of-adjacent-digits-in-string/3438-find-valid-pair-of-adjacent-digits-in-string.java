class Solution {
    public String findValidPair(String s) {
        int[] arr = new int[10];
        for(char c : s.toCharArray()){
            arr[c - '0']++;
        }

        for(int i = 1 ; i < s.length() ; i++){
            char prev = s.charAt(i-1);
            char curr = s.charAt(i);
            int diff = prev - curr;
            if(prev != curr){
                if(arr[prev - '0'] == (prev - '0') && arr[curr - '0'] == (curr - '0')){
                    StringBuilder sb = new StringBuilder();
                    sb.append(prev).append(curr);
                    return sb.toString();
                }
            }
        }

        return "";

        // StringBuilder sb = new StringBuilder();
        // for(char c : s.toCharArray()){
        //     int x = c - '0';
        //     if(arr[x] == x){
        //         sb.append((char)(x + '0'));
        //         arr[x] = -1;
        //     }
        // }
        // if(sb.length() <= 1) return "";
        // return sb.toString();
    }
}