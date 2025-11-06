package graph.topo;

import graph.util.Graph;
import java.util.*;

public class TopologicalSort {
    public static List<Integer> sort(Graph g) {
        int n = g.size();
        int[] indeg = new int[n];
        for (int u = 0; u < n; u++)
            for (int[] e : g.getAdj().get(u))
                indeg[e[0]]++;

        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++)
            if (indeg[i] == 0) q.add(i);

        List<Integer> order = new ArrayList<>();
        while (!q.isEmpty()) {
            int u = q.poll();
            order.add(u);
            for (int[] e : g.getAdj().get(u)) {
                indeg[e[0]]--;
                if (indeg[e[0]] == 0)
                    q.add(e[0]);
            }
        }
        return order;
    }
}
