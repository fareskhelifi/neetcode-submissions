class Solution {
    private int[] cache;
    public int minCostClimbingStairs(int[] cost) {
        cache = new int[cost.length];
        Arrays.fill(cache, -1);
        return Math.min(dfs(0, cost), dfs(1, cost));
    }

    private int dfs(int index, int[] cost) {
        if (index >= cost.length) return 0;
        
        if (cache[index] != -1) return cache[index];

        int oneStep = dfs(index + 1, cost);
        int twoStep = dfs(index + 2, cost);
        return cache[index] = cost[index] + Math.min(oneStep, twoStep); 
    }
}
