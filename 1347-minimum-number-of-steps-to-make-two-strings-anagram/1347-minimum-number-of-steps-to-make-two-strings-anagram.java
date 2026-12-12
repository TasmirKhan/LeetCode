class Solution {
    public int minSteps(String s, String t) {
        int[] sfreq = new int[26];
        int[] tfreq = new int[26];

        for(int i = 0 ; i < s.length() ; i++){
            char c = s.charAt(i);
            char c2 = t.charAt(i);
            sfreq[c - 'a']++;
            tfreq[c2 - 'a']++;
        }        

        int ans = 0;
        for(int i = 0 ; i < 26 ; i++){
            if(sfreq[i] > tfreq[i]){ ans += sfreq[i]- tfreq[i]; }
        }

        return ans;

    }
}