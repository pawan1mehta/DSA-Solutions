class Solution {
    
    private boolean cycle(int node, int parent, List<List<Integer>> adjList, boolean[] visited) {
        visited[node] = true;
        
        for(int adjNode : adjList.get(node)) {
            if(!visited[adjNode]) {
                if(cycle(adjNode, node, adjList, visited)) {
                    return true;
                }
            } else if(parent != adjNode) {
                return true;
            }
        }
        
        return false;
    }
    
    public boolean isTree(int V, int[][] edges) {
        List<List<Integer>> adjList = constructAdjList(V, edges);
        
        boolean[] visited = new boolean[V];
        
        if(cycle(0, -1, adjList, visited)) {
            return false;
        }
        
        for(int u = 0; u < V; u++) {
            if(!visited[u]) {
                return false;
            }
        }
        
        return true;
    }
    
    private List<List<Integer>> constructAdjList(int V, int[][] edges) {
        List<List<Integer>> adjList = new ArrayList<>();

        for(int i = 0; i < V; i++) {
            adjList.add(new ArrayList<>());
        }

        int u, v;
        for(int[] edge : edges) {
            u = edge[0]; v = edge[1];
            adjList.get(u).add(v);
            adjList.get(v).add(u);
        }

        return adjList;
    }
}