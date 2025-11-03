import graph.utils.Graph;
import graph.scc.TarjanSCC;
import graph.topo.TopologicalSort;
import graph.dagsp.DAGPaths;
import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

public class GraphTest {
    @Test
    void testSCC() {
        Graph g = new Graph(4);
        g.addEdge(0, 1, 1); g.addEdge(1, 2, 1); g.addEdge(2, 0, 1); g.addEdge(2, 3, 1);
        TarjanSCC scc = new TarjanSCC(g);
        var comps = scc.run();
        assertEquals(2, comps.size());
    }

    @Test
    void testTopoSort() {
        Graph g = new Graph(3);
        g.addEdge(0, 1, 1); g.addEdge(1, 2, 1);
        var order = TopologicalSort.kahn(g);
        assertEquals(List.of(0, 1, 2), order);
    }

    @Test
    void testShortestPath() {
        Graph g = new Graph(3);
        g.addEdge(0, 1, 2); g.addEdge(1, 2, 3);
        DAGPaths d = new DAGPaths(g);
        var res = d.shortest(0);
        assertEquals(5, res.get(2));
    }
}
