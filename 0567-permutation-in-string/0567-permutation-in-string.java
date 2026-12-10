class Solution {

    private boolean match(int[] arr1, int[] arr2){
        for(int i = 0 ; i < 26 ; i++){
            if(arr1[i] != arr2[i]){ return false;}
        }
        return true;
    }

    public boolean checkInclusion(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();

        if(m > n){ return false;}

        int[] s1freq = new int[26];
        int[] s2freq = new int[26];
        
        for(int i = 0 ; i < m ; i++){
            s1freq[s1.charAt(i) - 'a']++;
            s2freq[s2.charAt(i) - 'a']++;
        }

        for(int i = 0 ; i < n-m ; i++){
            if(match(s1freq, s2freq)) return true;
            s2freq[s2.charAt(i) - 'a']--;
            s2freq[s2.charAt(i+m) - 'a']++;
        }

        return match(s1freq, s2freq);

    }
}