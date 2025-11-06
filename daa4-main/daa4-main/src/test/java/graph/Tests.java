package graph;

import graph.util.*;
import graph.scc.*;
import graph.dagsp.*;
import java.util.*;

public class Tests {
    public static Graph exampleGraph() {
        Graph g = new Graph(6);
        g.addEdge(0, 1, 5);
        g.addEdge(1, 2, 3);
        g.addEdge(2, 3, 1);
        g.addEdge(3, 1, 1);
        g.addEdge(3, 4, 6);
        g.addEdge(4, 5, 2);
        return g;
    }

    public static String runPipeline(Graph g) {
        TarjanSCC scc = new TarjanSCC(g);
        Graph dag = Condensation.buildCondensation(g);
        int[] dist = DagShortestPaths.shortestPath(dag, 0);
        return "SCC count: " + scc.getSCCs().size() + "\n" +
                "DAG nodes: " + dag.size() + "\n" +
                "Distances: " + Arrays.toString(dist);
    }
}
