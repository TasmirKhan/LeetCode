class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int idx = 0;
        int n = s.length();
        if( n < words[0].length()) return false;
        for(String word : words){
            int i = 0;
            while(idx < n && i < word.length()){
                if(s.charAt(idx) != word.charAt(i)) return false;
                idx++; i++;
            }
            if (i < word.length()) return false;
            if(idx == n) return true;
        }

        return idx == n;
    }
}