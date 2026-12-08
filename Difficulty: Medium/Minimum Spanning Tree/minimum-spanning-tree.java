class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int V = adj.size();
        
        PriorityQueue<int[]> bfs = new PriorityQueue<>(new Comparator<int[]>(){
           public int compare(int[] a, int[] b) {
               return Integer.compare(a[0], b[0]);
           } 
        });
        
        boolean[] MST = new boolean[V];
        int[] dist = new int[V];
        
        Arrays.fill(dist, Integer.MAX_VALUE);
        
        dist[0] = 0;
        bfs.add(new int[]{0, 0});
        
        while(!bfs.isEmpty()) {
            int[] node = bfs.poll();
            int nd = node[1];
            
            MST[nd] = true;
            
            for(ArrayList<Integer> adjNode : adj.get(nd)) {
                int nextNode = adjNode.get(0);
                int weight = adjNode.get(1);
                
                if(MST[nextNode] == false && dist[nextNode] > weight) {
                    dist[nextNode] = weight;
                    bfs.add(new int[]{dist[nextNode], nextNode});
                }
            }
        }
        
        int cost = 0;
        for(int i = 0; i < V; i++) {
            cost += dist[i];
        }
        
        return cost;
    }
}