class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        List<int[]> edges = new ArrayList<>();

        int[] parent = new int[n];
        int[] rank = new int[n];

        int provinces = n;

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 1;
        }

        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if (isConnected[r][c] == 1) {
                    edges.add(new int[] {r, c});
                }
            }
        }

        for (int[] edge : edges) {
            provinces -= union(edge[0], edge[1], parent, rank);
        }

        return provinces;
    }

    private int union(int node1, int node2, int[] parent, int[] rank) {
        int p1 = find(node1, parent);
        int p2 = find(node2, parent);

        if (p1 == p2) return 0;

        if (rank[p1] > rank[p2]) {
            parent[p2] = p1;
            rank[p1] += rank[p2];
        } else {
            parent[p1] = p2;
            rank[p2] += rank[p1];
        }

        return 1;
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