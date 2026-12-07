class Solution {
    
    int[][] memo;
    
    private int solve(int src, int dst, int k, ArrayList<ArrayList<int[]>> adjList) {
        if(k < 0) {
            return Integer.MAX_VALUE;
        }
        
        if(src == dst) {
            return 0;
        }
        
        if(memo[src][k] != -1) {
            return memo[src][k];
        }
        
        int minCost = Integer.MAX_VALUE;
        for(int[] adjNode : adjList.get(src)) {
            int node = adjNode[0];
            int ct = adjNode[1];
            
            int currCost = solve(node, dst, k - 1, adjList);
            if(currCost != Integer.MAX_VALUE) {
                minCost = Math.min(minCost, currCost + ct);
            }
        }
        
        return memo[src][k] = minCost;
    }
    
    public int findCheapestCost(int V, int[][] edges, int src, int dst, int k) {
        ArrayList<ArrayList<int[]>> adjList = constructAdjList(V, edges);
        
        memo = new int[V][k + 2];
        for(int i = 0; i < V; i++) {
            Arrays.fill(memo[i], -1);
        }
        
        int res = solve(src, dst, k + 1, adjList);
        return res == Integer.MAX_VALUE ? -1 : res;
    }
    
    private ArrayList<ArrayList<int[]>> constructAdjList(int V, int[][] edges) {
        ArrayList<ArrayList<int[]>> adjList = new ArrayList<>();

        for(int i = 0; i < V; i++) {
            adjList.add(new ArrayList<>());
        }

        int u, v, w;
        for(int[] edge : edges) {
            u = edge[0]; v = edge[1]; w = edge[2];
            adjList.get(u).add(new int[]{v, w});
        }

        return adjList;
    }
}