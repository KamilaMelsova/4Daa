package graph;

import graph.util.*;
import graph.scc.*;
import graph.topo.*;
import graph.dagsp.*;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class SmartCityMain {
    public static void main(String[] args) throws Exception {
        System.out.println("SMART CITY SCHEDULING\n");

        Path dataDir = Path.of("src/main/resources/data");
        if (!Files.exists(dataDir)) {
            System.out.println("Data directory not found! Run DatasetGenerator first.");
            return;
        }
        List<Path> jsonFiles = Files.list(dataDir)
                .filter(p -> p.toString().endsWith(".json"))
                .sorted()
                .toList();

        if (jsonFiles.isEmpty()) {
            System.out.println("No JSON datasets found. Generate them first!");
            return;
        }
        for (Path file : jsonFiles) {
            processFile(file);
        }

        System.out.println("\n All datasets processed successfully!");
    }

    private static void processFile(Path filePath) {
        String fileName = filePath.getFileName().toString();
        String outputPath = "output/" + fileName.replace(".json", "_full_output.json");

        System.out.println("Processing: " + fileName);

        try {
            Graph g = JsonLoader.load(filePath.toString());

            TarjanSCC scc = new TarjanSCC(g);
            int sccCount = scc.getSCCs().size();

            Graph dag = Condensation.buildCondensation(g);

            List<Integer> topo = TopologicalSort.sort(dag);

            int[] dist = DagShortestPaths.shortestPath(dag, 0);

            JSONObject result = new JSONObject();
            result.put("file", fileName);
            result.put("nodes", g.size());
            result.put("edges", g.edgeCount());
            result.put("scc_count", sccCount);
            result.put("topo_order", new JSONArray(topo));
            result.put("distances", new JSONArray(dist));

            Files.createDirectories(Path.of("output"));
            Files.writeString(Path.of(outputPath), result.toString(2));

            System.out.println("SCC count: " + sccCount);
            System.out.println("Topological order: " + topo);
            System.out.println("Saved: " + outputPath + "\n");

        } catch (IOException e) {
            System.out.println("Failed to read: " + filePath);
        } catch (Exception e) {
            System.out.println("Error processing " + fileName + ": " + e.getMessage());
        }
    }
}
