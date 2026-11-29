class Solution {
    public boolean isAnagram(String s, String t) {
        int[] arr = new int[26];
        for(char c : s.toCharArray()){
            int temp = c - 'a';
            arr[temp]++;
        }
        for(char c : t.toCharArray()){
            int temp = c - 'a';
            arr[temp]--;
        }

        for(int i : arr){
            if(i != 0) return false;
        }
        return true;

    }
}