package graph.util;

import java.io.*;
import org.json.*;
import java.nio.file.*;

public class JsonLoader {
    public static Graph load(String path) throws IOException {
        String text = Files.readString(Path.of(path));
        JSONObject obj = new JSONObject(text);
        int n = obj.getInt("n");
        JSONArray edges = obj.getJSONArray("edges");
        Graph g = new Graph(n);
        for (int i = 0; i < edges.length(); i++) {
            JSONObject e = edges.getJSONObject(i);
            g.addEdge(e.getInt("u"), e.getInt("v"), e.getInt("w"));
        }
        return g;
    }
}
