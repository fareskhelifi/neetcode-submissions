class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;

        int[] parent = new int[n + 1];
        int[] rank = new int[n + 1];

        for (int i = 0; i <= n; i++) {
            parent[i] = i;
            rank[i] = 1;
        }

        for (int[] edge : edges) {
            if (!union(edge[0], edge[1], parent, rank)) return edge;
        }

        return new int[] {0, 0};
    }

    private boolean union(int u, int v, int[] parent, int[] rank) {
        int pu = find(u, parent);
        int pv = find(v, parent);

        if (pu == pv) return false;

        if (rank[pu] > rank[pv]) {
            parent[pv] = pu;
            rank[pu] += rank[pv];
        } else {
            parent[pu] = pv;
            rank[pv] += rank[pu];
        }
        return true;
    }

    private int find(int node, int[] parent) {
        int result = node;
        while (result != parent[result]) {
            parent[result] = parent[parent[result]];
            result = parent[result];
        }
        return result;
    }
}
