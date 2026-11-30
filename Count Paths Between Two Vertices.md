## 01. Count Paths Between Two Vertices

The problem can be found at the following link: [Question Link](https://www.geeksforgeeks.org/problems/possible-paths-between-2-vertices-1587115620/1)

### Problem Description

**Task:** Given a Directed Acyclic Graph (DAG) with V vertices numbered from 0 to V - 1, represented by an adjacency list adj[][], where adj[i] contains all vertices reachable from vertex i through a directed edge. You are also given two vertices u and v, count the total number of distinct paths from vertex u to vertex v. If no path exists between vertex u and vertex v, return 0.Note: Since the number of distinct paths can be very large, return modulo 10⁹ + 7.Examples:Input: adj[][] = [[1, 2, 4], [3, 4], [4], [2], []], u = 0, v = 4Output: 4

#### Examples

##### Example 1

- **Explanation:** There are 4 paths from 0 to 4. 0 - > 4 0 - > 1 - > 4 0 - > 2 - > 4 0 - > 1 - > 3 - > 2 - > 4.

##### Example 2

- **Input:**
```text
adj[][] = [[1, 3], [2, 3], [3], []], u = 0, v = 3Output: 3 There are 3 paths from 0 to 3. 0 - > 3 0 - > 1 - > 3 0 - > 1 - > 2 - > 3.
```

### Time and Auxiliary Space Complexity

- **Expected Time Complexity:** O(V + E)
- **Expected Auxiliary Space Complexity:** O(V + E)

### Accepted Solutions (1)

#### Solution 1 (Java)

- **Submitted:** 2026-11-30 11:47:22
- **Status:** Correct
- **Marks:** 4

```java
class Solution {
    public static final int MOD = 1_000_000_007;
    
    private int solve(int currNode, int destinationNode, ArrayList<ArrayList<Integer>> adj, int[] reachableToV) {
        if(currNode == destinationNode) {
            return 1;
        }
        
        if(reachableToV[currNode] == Integer.MAX_VALUE) {
            return 0;    
        }
        
        if(reachableToV[currNode] != -1) {
            return reachableToV[currNode];
        }
        
        int count = 0;
        for(int adjNode : adj.get(currNode)) {
            int res = solve(adjNode, destinationNode, adj, reachableToV);
            if(res != Integer.MAX_VALUE) {
                count = (count + res) % MOD;
            }
        }
        
        if(count > 0) {
            reachableToV[currNode] = count;
        } else {
            reachableToV[currNode] = Integer.MAX_VALUE;
        }
        
        return reachableToV[currNode];
    }
    
    public int countPaths(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        int nodes = adj.size();
        
        int[] reachableToV = new int[nodes];
        Arrays.fill(reachableToV, -1);
        
        int res = solve(u, v, adj, reachableToV);
        
        return res == Integer.MAX_VALUE ? 0 : res;
    }
}
```

*Generated on: 30/11/2026, 11:48:00*