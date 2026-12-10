class Solution {
    public int shortCycle(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        
        ArrayList<int[]> edges = new ArrayList<>();
        
        for(int u = 0; u < V; u++) {
            for(int v : adj.get(u)) {
                if(u < v) {
                    edges.add(new int[]{u, v});
                }
            }
        }
        
        int minLen = Integer.MAX_VALUE;
        
        for(int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            
            Queue<Integer> bfs = new LinkedList<>();
            
            int[] minDist = new int[V];
            Arrays.fill(minDist, -1);
            
            minDist[u] = 0;
            bfs.add(u);
            
            while(!bfs.isEmpty()) {
                int node = bfs.poll();
                
                for(int adjNode : adj.get(node)) {
                    if((node == u && adjNode == v) || (node == v || adjNode == u)) {
                        continue;
                    }
                    
                    if(minDist[adjNode] == -1) {
                        minDist[adjNode] = minDist[node] + 1;
                        bfs.add(adjNode);
                    }
                }
            }
            
            if(minDist[v] != -1) {
                minLen = Math.min(minLen, minDist[v] + 1);
            }
        }
        
        return minLen == Integer.MAX_VALUE ? -1 : minLen;
    }
}