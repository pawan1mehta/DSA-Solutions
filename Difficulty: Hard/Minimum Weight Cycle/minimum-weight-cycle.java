class Solution {
    
    private int shortestPath(int src, int dest, ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int V = adj.size();
        
        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        
        PriorityQueue<int[]> minHeap = new PriorityQueue<>(new Comparator<int[]>(){
            public int compare(int[] a, int[] b) {
                return Integer.compare(a[0], b[0]);
            }
        });
        
        dist[src] = 0;
        minHeap.add(new int[]{0, src});
        
        while(!minHeap.isEmpty()) {
            int[] currNode = minHeap.poll();
            int weight = currNode[0];
            int u = currNode[1];
            
            if(dist[u] < weight) {
                continue;
            }
            
            for(ArrayList<Integer> adjNode : adj.get(u)) {
                int v = adjNode.get(0);
                int wt = adjNode.get(1);
                
                if((u == src && v == dest) || (v == src || u == dest)) {
                    continue;
                }
                
                if(dist[v] > (dist[u] + wt)) {
                    dist[v] = dist[u] + wt;
                    minHeap.add(new int[]{dist[v], v});
                }
            }
        }
        
        return dist[dest];
    }
    
    public int findMinCycle(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int V = adj.size();
        
        int minWeightCycle = Integer.MAX_VALUE;
        
        for(int u = 0; u < V; u++) {
            for(ArrayList<Integer> edge : adj.get(u)) {
                int v = edge.get(0);
                int wt = edge.get(1);
                
                if(u < v) {
                    int weight = shortestPath(u, v, adj);
                    if(weight != Integer.MAX_VALUE) {
                        minWeightCycle = Math.min(minWeightCycle, wt + weight);
                    }
                }
            }
        }
        
        return minWeightCycle;
    }
}