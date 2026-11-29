class Node {
    public int node;
    public Set<Integer> visiters;
    public long ealiestTime;
    public boolean active;

    public Node(int node) {
        this.node = node;
        this.visiters = new HashSet<>();
        ealiestTime = Long.MAX_VALUE;
        this.active = false;
    }
}

class Solution {
    public long[] earliestActivationTimes(int n, int[][] edges, int[] requiredSignals) {
        List<List<int[]>> adjList = constructAdjList(n, edges);

        Node[] nodes = new Node[n];
        for(int v = 0; v < n; v++) {
            nodes[v] = new Node(v);
        }

        Queue<long[]> bfs = new PriorityQueue<>(new Comparator<long[]>(){
            public int compare(long[] a, long[] b) {
                return Long.compare(a[0], b[0]);
            }
        });

        nodes[0].ealiestTime = 0;
        bfs.add(new long[]{0 , 0, -1}); // time, receiver, sender

        while(!bfs.isEmpty()) {
            long[] tempNode = bfs.poll();
            long time = tempNode[0];
            int receiver = (int) tempNode[1];
            int sender = (int) tempNode[2];

            if(nodes[receiver].active) continue;
            
            if(receiver != 0) {
                nodes[receiver].visiters.add(sender);
                if(nodes[receiver].visiters.size() < requiredSignals[receiver]) {
                    continue;
                }
            }

            nodes[receiver].active = true;
            nodes[receiver].ealiestTime = time;

            for(int[] adjNode : adjList.get(receiver)) {
                int adjNd = adjNode[0];
                int dly = adjNode[1];
                if(!nodes[adjNd].active) {
                    bfs.add(new long[]{time + dly, adjNd, receiver});
                }
            }
        } 

        long[] res = new long[n];
        for(int i = 1; i < n; i++) {
            if(nodes[i].active) {
                res[i] = nodes[i].ealiestTime;
            } else {
                res[i] = -1;
            }
        }

        return res;
    }

    private List<List<int[]>> constructAdjList(int V, int[][] edges) {
        List<List<int[]>> adjList = new ArrayList<>();
        
        for(int i = 0; i < V; i++) {
            adjList.add(new ArrayList<>());
        }
        
        int u, v, dly;
        for(int[] edge : edges) {
            u = edge[0]; v = edge[1]; dly = edge[2];
            adjList.get(u).add(new int[]{v, dly});
        }
        
        return adjList;
    }
}