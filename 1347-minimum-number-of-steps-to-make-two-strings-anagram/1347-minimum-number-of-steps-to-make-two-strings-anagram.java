class Solution {
    public int minSteps(String s, String t) {
        int[] sfreq = new int[26];
        int[] tfreq = new int[26];

        for(char c : s.toCharArray()){
            sfreq[c - 'a']++;
        }        

        for(char c : t.toCharArray()){
            tfreq[c - 'a']++;
        }

        int ans = 0;
        for(int i = 0 ; i < 26 ; i++){
            if(sfreq[i] > tfreq[i]){ ans += sfreq[i]- tfreq[i]; }
        }

        return ans;

    }
}