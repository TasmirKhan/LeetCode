class Solution {
    public int findPermutationDifference(String s, String t) {
        int[] arr = new int[26];
        int idx = 0;
        int sum = 0;
        for(char c : s.toCharArray()){
            arr[c - 'a'] = idx++; 
        }

        for(int i = 0 ; i < t.length() ; i++){
            char c = t.charAt(i);
            int x = arr[c - 'a'];
            sum += Math.abs(x - i);
        }
        return sum ;
    }
}