class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {

        // Dijkstra's Algo. O(v+e)logv
        List<List<int[]>> adj = new ArrayList<>();
        for(int i = 0 ; i <= n ; i++){
            adj.add(new ArrayList<>());
        }

        for(int i = 0 ; i < times.length ; i++){
            int[] edge = times[i];
            int u = edge[0], v = edge[1], w = edge[2];
            adj.get(u).add(new int[]{v,w});
        }

        int[] dist = new int[n+1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> Integer.compare(a[0], b[0]));
        pq.add(new int[]{0,k});

        while(!pq.isEmpty()){
            int[] curr = pq.poll();
            int currD = curr[0];
            int currN = curr[1];

            if(currD > dist[currN]) continue;

            for(int[] arr : adj.get(currN)){
                int nextNode = arr[0];
                int weight = arr[1];

                int newD = currD + weight;
                if(newD < dist[nextNode]){
                    dist[nextNode] = newD;
                    pq.offer(new int[]{newD, nextNode});
                }
            }
        }

        int ans = 0;
        for(int i = 1 ; i <= n ; i++){
            if(dist[i] == Integer.MAX_VALUE) return -1;
            ans = Math.max(ans, dist[i]);
        }
        return ans;




        // Bellman ford algo. (12ms) O(ve); simpler
        // int[] dist = new int[n+1];
        // Arrays.fill(dist,Integer.MAX_VALUE);
        // dist[k] = 0;
        // for(int i = 1 ; i < n ; i++){
        //     for(int[] edge : times){
        //         int u = edge[0];
        //         int v = edge[1];
        //         int w = edge[2];
        //         if(dist[u] != Integer.MAX_VALUE && dist[u] + w < dist[v]){
        //             dist[v] = dist[u] + w;
        //         }
        //     }
        // }
        // int ans = 0;
        // for(int i = 1 ; i < n+1 ; i++){
        //     if(dist[i] == Integer.MAX_VALUE){ return -1;}
        //     ans = Math.max(ans, dist[i]);
        // }

        // return ans;
    }
}