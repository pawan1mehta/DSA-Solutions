class Solution {

    private int[][][] memo;

    private int solve(int idx, int bought, int[][] items, int budget, Map<Integer, Integer> indxNumCopies) {
        if(budget == 0 || idx >= items.length) {
            return 0;
        }

        if(memo[idx][budget][bought] != -1) {
            return memo[idx][budget][bought];
        }

        int opt1 = 0, opt2 = 0;

        if(items[idx][1] <= budget) {
            int count = (bought == 0 ? indxNumCopies.get(idx) : 1);
            opt1 = count + solve(idx, 1, items, budget - items[idx][1], indxNumCopies);
        }
        opt2 = solve(idx + 1, 0, items, budget, indxNumCopies);

        return memo[idx][budget][bought] = Math.max(opt1, opt2);
    }

    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;

        Map<Integer, Integer> indxNumCopies = new HashMap<>();

        for(int i = 0; i < n; i++) {
            indxNumCopies.put(i, 1);

            for(int j = 0; j < n; j++) {
                if(i == j) continue;
                if(items[j][0]%items[i][0] == 0) {
                    indxNumCopies.put(i, indxNumCopies.get(i) + 1);
                }
            }
        }

        memo = new int[n][budget + 1][2];
        for(int i = 0; i < n; i++) {
            for(int j = 0; j <= budget; j++) {
                Arrays.fill(memo[i][j], -1);
            }
        }

        return solve(0, 0, items, budget, indxNumCopies);
    }
}