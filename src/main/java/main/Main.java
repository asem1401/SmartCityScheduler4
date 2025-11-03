package main;

import com.google.gson.*;
import graph.utils.Graph;
import graph.scc.TarjanSCC;
import graph.topo.TopologicalSort;
import graph.dagsp.DAGPaths;

import java.io.File;
import java.io.FileReader;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        try {

            String path = "data/small/small1.json";
            File file = new File(path);


            if (!file.exists()) {
                System.out.println("Файл не найден: " + file.getAbsolutePath());
                System.out.println("Убедись, что data/ находится в корне проекта.");
                return;
            }


            Gson gson = new Gson();
            JsonObject obj = gson.fromJson(new FileReader(file), JsonObject.class);

            int n = obj.get("n").getAsInt();
            Graph g = new Graph(n);
            for (JsonElement e : obj.getAsJsonArray("edges")) {
                JsonObject o = e.getAsJsonObject();
                g.addEdge(o.get("u").getAsInt(), o.get("v").getAsInt(), o.get("w").getAsInt());
            }
            int source = obj.get("source").getAsInt();

            // === SCC ===
            TarjanSCC scc = new TarjanSCC(g);
            List<List<Integer>> comps = scc.run();
            System.out.println("\n=== SCC Components ===");
            for (int i = 0; i < comps.size(); i++)
                System.out.println("Component " + i + ": " + comps.get(i));

            // === Topological Sort ===
            List<Integer> topo = TopologicalSort.kahn(g);
            System.out.println("\n=== Topological order ===");
            System.out.println(topo);

            // === Shortest and Longest Paths ===
            DAGPaths dag = new DAGPaths(g);
            Map<Integer, Integer> sp = dag.shortest(source);
            Map<Integer, Integer> lp = dag.longest(source);

            System.out.println("\n=== Shortest distances from " + source + " ===");
            for (var e : sp.entrySet()) {
                int v = e.getKey(), d = e.getValue();
                System.out.println(v + ": " + (d == Integer.MAX_VALUE ? "∞ (unreachable)" : d));
            }

            System.out.println("\n=== Longest (critical) distances from " + source + " ===");
            for (var e : lp.entrySet()) {
                int v = e.getKey(), d = e.getValue();
                System.out.println(v + ": " + (d == Integer.MIN_VALUE ? "−∞ (unreachable)" : d));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}