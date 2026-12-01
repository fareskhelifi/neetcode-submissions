class Solution {
    public int countComponents(int n, int[][] edges) {
        int[] parent = new int[n];
        int[] rank = new int[n];
        int result = n;

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 1;
        }

        for (int[] edge : edges) {
            int node = edge[0], child = edge[1];
            result -= union(node, child, parent, rank);
        }
        return result;
    }

    private int find(int node, int[] parent) {
        int rootNode = node;

        while (rootNode != parent[rootNode]) {
            parent[rootNode] = parent[parent[rootNode]];
            rootNode = parent[rootNode];
        }

        return rootNode;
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
            rank[p2] += p1;
        }
        return 1;
    }
}
