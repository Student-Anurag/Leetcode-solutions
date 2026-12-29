class Solution {
    private int[] memo = new int[1 << 22];
    private int solve(int mask, int n, int[] indegree, List<List<Integer>> adj, int[] score) {
        if(mask == (1 << n) - 1)
            return 0;
        if(memo[mask] != -1)
            return memo[mask];
        int pos = Integer.bitCount(mask) + 1;
        int best = 0;
        for(int i = 0; i < n; i++) {
            if((mask & (1 << i)) != 0) // ith node is already visited
                continue;
            if(indegree[i] != 0) // Parents are pending to be visited
                continue;
            List<Integer> children = adj.get(i);
            for(int child : children)
                indegree[child]--;
            best = Math.max(best, score[i] * pos + solve(mask | (1 << i), n, indegree, adj, score));
            for(int child : children)
                indegree[child]++;
        }
        return memo[mask] = best;
    }

    public int maxProfit(int n, int[][] edges, int[] score) {
        if (edges.length == 0) {
            Arrays.sort(score);
            int total = 0;
            for (int i = 0; i < n; i++)
                total += score[i] * (i + 1);
            return total;
        }
        int[] indegree = new int[n];
        List<List<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < n; i++)
            adj.add(new ArrayList<>());
        for(int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
            indegree[edge[1]]++;
        }
        Arrays.fill(memo, -1);
        return solve(0, n, indegree, adj, score);
    }
}