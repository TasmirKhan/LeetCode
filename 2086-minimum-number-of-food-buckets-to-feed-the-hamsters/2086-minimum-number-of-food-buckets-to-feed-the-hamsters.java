class Solution {
    public int minimumBuckets(String hamsters) {
        
        int n = hamsters.length();
        int count = 0;
        boolean[] arr = new boolean[n];
        for(int i = 0 ; i < n ; i++){
            if(hamsters.charAt(i) == 'H'){
                if(i > 0 && arr[i-1]){
                    continue;
                }
                if(i+1 < n && hamsters.charAt(i+1) == '.'){
                    arr[i+1] = true; count++;
                }

                else if(i > 0 && hamsters.charAt(i-1) == '.'){
                    arr[i-1] = true; count++;
                }

                else{ return -1; }
            }
        }
        return count;
    }
}