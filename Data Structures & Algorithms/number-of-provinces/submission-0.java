class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        Map<Integer, List<Integer>> adj = new HashMap<>();
        Set<Integer> visit = new HashSet<>();

        int provinces = 0;

        for (int r = 0; r < n; r++) {
            adj.put(r, new ArrayList<>());
            for (int c = 0; c < n; c++) {
                if (r == c) continue;
                if (isConnected[r][c] == 1) {
                    adj.get(r).add(c);
                }
            }
        }

        for (int city = 0; city < n; city++) {
            if (!visit.contains(city)) {
                dfs(city, -1, adj, visit);
                provinces++;
            }
        }

        return provinces;
    }

    private void dfs(int city, int prevCity, Map<Integer, List<Integer>> adj, Set<Integer> visit) {
        if (!visit.add(city)) return;
        for (int neighbor : adj.get(city)) {
            if (neighbor == prevCity) continue;
            dfs(neighbor, city, adj, visit);
        }
        return;
    }
}