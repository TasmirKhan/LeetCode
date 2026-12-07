class Solution {
    public int minimumBuckets(String hamsters) {
        if(hamsters.contains("HHH") || hamsters.startsWith("HH") || hamsters.endsWith("HH")) return -1;
        int n = hamsters.length();
        if(n == 1){if(hamsters.charAt(0) == 'H') return -1; else return 0;}
        int count = 0;
        boolean[] arr = new boolean[n];
        for(int i = 0 ; i < n ; i++){
            char c = hamsters.charAt(i);
           if (c == 'H' && (i == 0 || !arr[i - 1]) && (i == n - 1 || !arr[i + 1])) {
                if(i == 0){
                    arr[i+1] = true; count++;
                }
                else if(i > 0 && i < n-1){
                    if(arr[i-1] || arr[i+1]) continue;
                    arr[i+1] = true; count++;
                }

                if(i == n-1){
                    if(arr[i-1]) continue;
                    arr[i-1] = true; count++;
                }
            }
        }
        return count;
    }
}