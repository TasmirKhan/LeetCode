class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int n = intervals.length;
        int i = 0;
        List<int[]> res = new ArrayList<>();

        int start = newInterval[0];
        int end = newInterval[1];

        while(i < n && start > intervals[i][1]){
            res.add(intervals[i]);
            i++;
        }

        while(i <n && end >= intervals[i][0]){
            start = Math.min(start, intervals[i][0]);
            end = Math.max(end, intervals[i][1]);
            i++;
        }
        res.add(new int[]{start,end});

        while(i < n){
            res.add(intervals[i]);
            i++;
        }

        return res.toArray(new int[res.size()][]);


    //     int n = intervals.length;
    //     //int[][] res = new int[n][2];

    //     int min = newInterval[0];
    //     int max = newInterval[1];
    //     boolean sign = true;

    //     List<List<Integer>> lst = new ArrayList<>();
    //     for(int i = 0 ; i < n ; i++){

    //         int x = intervals[i][0];
    //         int y = intervals[i][1];

    //         if(sign && min >= x && min <= y){
    //             sign = !sign;
    //             int start = Math.min(min, x);
    //             int end = max;
    //             if(max <= y){ end = y;}
    //             else{
    //             while(i < n){
    //                 int x1 = intervals[i][0];
    //                 int y1 = intervals[i][1];
    //                 if(max < y1 && max >= x1){
    //                     end = y1;
    //                     break;
    //                 }
    //                 else if(max == x1 || max == y1){
    //                     end = Math.max(max, y1);
    //                     break;
    //                 }
    //                 else{
    //                     end = Math.max(max, y1);
    //                 }
    //                 i++;

    //             } }

    //             lst.add(Arrays.asList(start, end));

    //         }else{  lst.add(Arrays.asList(x,y)); }
    //     }

    //     return lst.stream()
    // .map(innerList -> innerList.stream().mapToInt(Integer::intValue).toArray())
    // .toArray(int[][]::new);
    }
}