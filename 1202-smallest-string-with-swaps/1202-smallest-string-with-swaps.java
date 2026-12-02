class Solution {

    private void dfs(int idx, 
        StringBuilder str, 
        int group, 
        Set<Integer> visited,
        Map<Integer, Integer> groupMp, 
        String s,
        ArrayList<ArrayList<Integer>> adjList) {
        if(visited.contains(idx)) {
            return;
        }

        str.append(s.charAt(idx));
        groupMp.put(idx, group);
        visited.add(idx);

        for(int adjNode : adjList.get(idx)) {
            dfs(adjNode, str, group, visited, groupMp, s, adjList);
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();

        ArrayList<ArrayList<Integer>> adjList = constructAdjList(n, pairs);

        Map<Integer, Integer> groupMp = new HashMap<>();
        Map<Integer, Stack<Character>> listMp = new HashMap<>();

        Set<Integer> visited = new HashSet<>();

        int group = 0;
        for(int i = 0; i < n; i++) {
            if(visited.contains(i)) {
                continue;
            }

            groupMp.put(i, group);
            

            StringBuilder currStr = new StringBuilder();
            dfs(i, currStr, group, visited, groupMp, s, adjList);

            char[] chStr = currStr.toString().toCharArray();
            Arrays.sort(chStr);

            listMp.put(group, new Stack<>());
            for(int j = chStr.length - 1; j >= 0; j--) {
                listMp.get(group).push(chStr[j]);
            }

            group++;
        }

        StringBuilder res = new StringBuilder();
        for(int i = 0; i < n; i++) {
            int grp = groupMp.get(i);
            res.append(listMp.get(grp).pop());
        }

        return res.toString();
    }

    private ArrayList<ArrayList<Integer>> constructAdjList(int n, List<List<Integer>> pairs) {
        ArrayList<ArrayList<Integer>> adjList = new ArrayList<>();
        
        for(int i = 0; i < n; i++) {
            adjList.add(new ArrayList<>());
        }

        for(List<Integer> pair : pairs) {
            adjList.get(pair.get(0)).add(pair.get(1));
            adjList.get(pair.get(1)).add(pair.get(0));
        }

        return adjList;
    }
}