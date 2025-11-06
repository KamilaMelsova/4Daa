package graph.util;

import java.util.*;

public class Graph {
    private int n;
    private List<List<int[]>> adj;

    public Graph(int n) {
        this.n = n;
        adj = new ArrayList<>();
        for (int i = 0; i < n; i++)
            adj.add(new ArrayList<>());
    }

    public void addEdge(int u, int v, int w) {
        adj.get(u).add(new int[]{v, w});
    }
    public int edgeCount() {
        int c = 0;
        for (List<int[]> edges : adj) {
            c += edges.size();
        }
        return c;
    }

    public int size() {
        return n;
    }

    public List<List<int[]>> getAdj() {
        return adj;
    }

    public Graph reverse() {
        Graph rev = new Graph(n);
        for (int u = 0; u < n; u++) {
            for (int[] e : adj.get(u)) {
                rev.addEdge(e[0], u, e[1]);
            }
        }
        return rev;
    }
}

