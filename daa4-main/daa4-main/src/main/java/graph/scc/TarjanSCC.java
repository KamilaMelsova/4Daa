package graph.scc;

import graph.util.Graph;
import java.util.*;

public class TarjanSCC {
    private Graph g;
    private int[] ids, low;
    private boolean[] onStack;
    private Stack<Integer> stack;
    private List<List<Integer>> sccs;
    private int id;

    public TarjanSCC(Graph g) {
        this.g = g;
        int n = g.size();
        ids = new int[n];
        low = new int[n];
        onStack = new boolean[n];
        stack = new Stack<>();
        sccs = new ArrayList<>();
        Arrays.fill(ids, -1);
        id = 0;

        for (int i = 0; i < n; i++)
            if (ids[i] == -1) dfs(i);
    }

    private void dfs(int at) {
        stack.push(at);
        onStack[at] = true;
        ids[at] = low[at] = id++;

        for (int[] e : g.getAdj().get(at)) {
            int to = e[0];
            if (ids[to] == -1) dfs(to);
            if (onStack[to]) low[at] = Math.min(low[at], low[to]);
        }

        if (ids[at] == low[at]) {
            List<Integer> scc = new ArrayList<>();
            while (true) {
                int node = stack.pop();
                onStack[node] = false;
                low[node] = ids[at];
                scc.add(node);
                if (node == at) break;
            }
            sccs.add(scc);
        }
    }

    public List<List<Integer>> getSCCs() {
        return sccs;
    }

    public int[] getComponentIds() {
        return low;
    }
}
