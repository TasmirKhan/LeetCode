class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        // for the given constraint: 1 <= bulbs[i] <= 100 (this is the best approach)
        int n = bulbs.size();
        if(n <= 1) return bulbs;
        List<Integer> lst = new ArrayList<>();

        int[] arr = new int[101];
        for(int i = 0 ; i < n ; i++){
            arr[bulbs.get(i)]++;
        }

        for(int i = 0 ; i < 101; i++){
            if(arr[i]%2 == 1){lst.add(i);}
        }

        return lst;

        // if the constraint is getting higher than this will be better approach.
        // Collections.sort(bulbs);
        // int i = 0, j = i+1;
        // while(j < n){
        //     while(j < n && bulbs.get(j) == bulbs.get(i)) j++;
        //     int x = j - i;
        //     if(x%2 == 1) lst.add(bulbs.get(i));
        //     i = j;
        // }

        // return lst;
    }
}