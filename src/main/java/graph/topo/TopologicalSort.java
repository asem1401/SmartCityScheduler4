package graph.topo;

import graph.utils.Graph;
import java.util.*;

public class TopologicalSort {
    public static List<Integer> kahn(Graph g) {
        int[] indeg = new int[g.n];
        for (int u = 0; u < g.n; u++) for (Graph.Edge e : g.adj.get(u)) indeg[e.v]++;
        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < g.n; i++) if (indeg[i] == 0) q.add(i);
        List<Integer> order = new ArrayList<>();
        while (!q.isEmpty()) {
            int u = q.poll();
            order.add(u);
            for (Graph.Edge e : g.adj.get(u)) if (--indeg[e.v] == 0) q.add(e.v);
        }
        return order;
    }
}
