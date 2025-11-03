package graph.scc;

import graph.utils.Graph;
import java.util.*;

public class TarjanSCC {
    private Graph g;
    private int time;
    private int[] low, disc;
    private boolean[] onStack;
    private Deque<Integer> stack;
    private List<List<Integer>> sccList;

    public TarjanSCC(Graph g) { this.g = g; }

    public List<List<Integer>> run() {
        int n = g.n;
        time = 0;
        low = new int[n];
        disc = new int[n];
        onStack = new boolean[n];
        stack = new ArrayDeque<>();
        sccList = new ArrayList<>();
        Arrays.fill(disc, -1);
        for (int i = 0; i < n; i++) if (disc[i] == -1) dfs(i);
        return sccList;
    }

    private void dfs(int u) {
        disc[u] = low[u] = ++time;
        stack.push(u);
        onStack[u] = true;

        for (Graph.Edge e : g.adj.get(u)) {
            int v = e.v;
            if (disc[v] == -1) {
                dfs(v);
                low[u] = Math.min(low[u], low[v]);
            } else if (onStack[v]) {
                low[u] = Math.min(low[u], disc[v]);
            }
        }

        if (low[u] == disc[u]) {
            List<Integer> comp = new ArrayList<>();
            while (true) {
                int v = stack.pop();
                onStack[v] = false;
                comp.add(v);
                if (v == u) break;
            }
            sccList.add(comp);
        }
    }
}
