class Solution {

    private boolean equal(int[] p, int[] s){
        for(int i = 0 ; i < 26 ; i++){
            if(p[i] != s[i]) return false;
        }
        return true;
    }
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> lst = new ArrayList<>();
        if(p.length() > s.length()) return lst;
        int[] pfreq = new int[26];
        int[] sfreq = new int[26];

        for(int i = 0 ; i < p.length(); i++){
            pfreq[p.charAt(i) - 'a']++;
            sfreq[s.charAt(i) - 'a']++;
        }
        int i = 0;
        for( i = 0 ; i < s.length() - p.length() ; i++){
            if(equal(pfreq, sfreq)){ lst.add(i); }
            sfreq[s.charAt(i) - 'a']--;
            sfreq[s.charAt(i + p.length()) - 'a']++;
        }

        if(equal(pfreq, sfreq)) lst.add(i);


        return lst;
    }
}