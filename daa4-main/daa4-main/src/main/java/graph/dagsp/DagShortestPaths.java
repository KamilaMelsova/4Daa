package graph.dagsp;

import graph.util.Graph;
import graph.topo.TopologicalSort;
import java.util.*;

public class DagShortestPaths {
    public static int[] shortestPath(Graph g, int src) {
        int n = g.size();
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        List<Integer> topo = TopologicalSort.sort(g);

        for (int u : topo) {
            if (dist[u] != Integer.MAX_VALUE) {
                for (int[] e : g.getAdj().get(u)) {
                    int v = e[0], w = e[1];
                    if (dist[v] > dist[u] + w)
                        dist[v] = dist[u] + w;
                }
            }
        }
        return dist;
    }
}
