class Solution {

    private int maxScore(int currNode, ArrayList<ArrayList<int[]>> adjList, int[] op, int[] score) {
        if(adjList.get(currNode).size() == 0) {
            return score[currNode];
        }

        int minScore = Integer.MAX_VALUE;
        int totalScore = 0;

        for(int[] adjNode : adjList.get(currNode)) {
            int node = adjNode[0];

            int currScore = maxScore(node, adjList, op, score);

            totalScore += currScore;
            minScore = Math.min(minScore, currScore);
        }
        
        int cost = totalScore;
        if(op[currNode] == 0) {
            if(minScore < 0) {
                cost += Math.abs(minScore);
            }
        } else {
            if(minScore < 0) {
                cost += Math.abs(minScore);
            } else {
                cost -= Math.abs(minScore);
            }
        }
        
        return score[currNode] + cost;
    }

    public int maxScore(int[] parent, int[] op, int[] score) {
        ArrayList<ArrayList<int[]>> adjList = constructAdjList(parent, op, score);
        return maxScore(0, adjList, op, score);
    }

    private ArrayList<ArrayList<int[]>> constructAdjList(int[] parent, int[] op, int[] score) {
        int n = parent.length;

        ArrayList<ArrayList<int[]>> adjList = new ArrayList<>();
        for(int i = 0; i < n; i++) {
            adjList.add(new ArrayList<>());
        }

        for(int i = 1; i < n; i++) {
            adjList.get(parent[i]).add(new int[]{i, op[i], score[i]});
        }

        return adjList;
    }
}