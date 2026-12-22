class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        if(n <= k) return 0;
        int[] numbers = new int[26];
        for(char c : s.toCharArray()){
            numbers[c - 'a']++;
        } 
        Arrays.sort(numbers);
        for (int i = 0; i < numbers.length / 2; i++) {
            int temp = numbers[i];
            numbers[i] = numbers[numbers.length - 1 - i];
            numbers[numbers.length - 1 - i] = temp;
        }
        int idx = 0;
        while(k > 0){
            idx++;
            k--;
        }
        int sum = 0;
        while(idx < 26){ sum += numbers[idx++]; }
        return sum;

    }
}