package graph.dagsp;

import graph.utils.Graph;
import graph.topo.TopologicalSort;
import java.util.*;

public class DAGPaths {
    private Graph g;
    public DAGPaths(Graph g) { this.g = g; }

    public Map<Integer, Integer> shortest(int src) {
        List<Integer> topo = TopologicalSort.kahn(g);
        Map<Integer, Integer> dist = new HashMap<>();
        for (int i = 0; i < g.n; i++) dist.put(i, Integer.MAX_VALUE);
        dist.put(src, 0);
        for (int u : topo) {
            if (dist.get(u) != Integer.MAX_VALUE) {
                for (Graph.Edge e : g.adj.get(u)) {
                    if (dist.get(e.v) > dist.get(u) + e.w)
                        dist.put(e.v, dist.get(u) + e.w);
                }
            }
        }
        return dist;
    }

    public Map<Integer, Integer> longest(int src) {
        List<Integer> topo = TopologicalSort.kahn(g);
        Map<Integer, Integer> dist = new HashMap<>();
        for (int i = 0; i < g.n; i++) dist.put(i, Integer.MIN_VALUE);
        dist.put(src, 0);
        for (int u : topo) {
            if (dist.get(u) != Integer.MIN_VALUE) {
                for (Graph.Edge e : g.adj.get(u)) {
                    if (dist.get(e.v) < dist.get(u) + e.w)
                        dist.put(e.v, dist.get(u) + e.w);
                }
            }
        }
        return dist;
    }
}
