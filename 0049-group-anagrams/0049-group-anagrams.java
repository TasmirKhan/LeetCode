class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        Map<String,List<String>> map = new HashMap<>();

        for(String str : strs){
            int[] arr = new int[26];
            for(char c : str.toCharArray()){
                int x = c - 'a';
                arr[x]++;
            }            
            StringBuilder key = new StringBuilder(52);
            for(int i : arr){
                key.append(i).append('#');
            }
            // Arrays.sort(arr);
            // String key = new String(arr);

            map.computeIfAbsent(key.toString(), k -> new ArrayList()).add(str);
        }

        return new ArrayList<>(map.values());
    }
}