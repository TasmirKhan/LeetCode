class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        int n = bulbs.size();
        if(n <= 1) return bulbs;
        List<Integer> lst = new ArrayList<>();
        Collections.sort(bulbs);
        int i = 0, j = i+1;
        while(j < n){
            while(j < n && bulbs.get(j) == bulbs.get(i)) j++;
            int x = j - i;
            if(x%2 == 1) lst.add(bulbs.get(i));
            i = j;
        }

        return lst;
    }
}