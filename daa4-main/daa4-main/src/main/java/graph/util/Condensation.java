package graph.util;

import graph.scc.TarjanSCC;
import java.util.*;

public class Condensation {
    public static Graph buildCondensation(Graph g) {
        TarjanSCC tarjan = new TarjanSCC(g);
        int[] comp = tarjan.getComponentIds();
        int n = g.size();
        Set<String> added = new HashSet<>();

        int maxComp = Arrays.stream(comp).max().orElse(0) + 1;
        Graph dag = new Graph(maxComp);

        for (int u = 0; u < n; u++) {
            for (int[] e : g.getAdj().get(u)) {
                int v = e[0];
                if (comp[u] != comp[v]) {
                    String key = comp[u] + "-" + comp[v];
                    if (added.add(key))
                        dag.addEdge(comp[u], comp[v], e[1]);
                }
            }
        }
        return dag;
    }
}
