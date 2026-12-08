
class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {

        int n = intervals.length;

        int min = newInterval[0];
        int max = newInterval[1];

        boolean sign = true;

        List<List<Integer>> lst = new ArrayList<>();

        for(int i = 0; i < n; i++) {

            int x = intervals[i][0];
            int y = intervals[i][1];

            // FIX 1: Check whether the current interval overlaps
            // or touches the new interval.
            if(sign && min <= y && max >= x) {

                sign = false;

                int start = Math.min(min, x);
                int end = Math.max(max, y);

                // FIX 2: Check the NEXT interval before merging it.
                // Don't merge intervals that start after current end.
                while(i + 1 < n && intervals[i + 1][0] <= end) {

                    i++;

                    int x1 = intervals[i][0];
                    int y1 = intervals[i][1];

                    // FIX 3: Expand the ending boundary.
                    end = Math.max(end, y1);
                }

                lst.add(Arrays.asList(start, end));

            } else {

                // FIX 4: If insertion hasn't happened and the
                // new interval belongs before this interval,
                // insert it first.
                if(sign && max < x) {
                    lst.add(Arrays.asList(min, max));
                    sign = false;
                }

                lst.add(Arrays.asList(x, y));
            }
        }

        // FIX 5: If no overlap occurred and insertion wasn't
        // performed inside the loop, append the new interval.
        if(sign) {
            lst.add(Arrays.asList(min, max));
        }

        return lst.stream()
            .map(innerList ->
                innerList.stream()
                    .mapToInt(Integer::intValue)
                    .toArray())
            .toArray(int[][]::new);
    }
}
