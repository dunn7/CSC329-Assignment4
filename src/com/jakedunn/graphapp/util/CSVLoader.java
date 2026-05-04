package com.jakedunn.graphapp.util;

import com.jakedunn.graphapp.model.Graph;
import com.jakedunn.graphapp.model.Vertex;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CSVLoader {

    public static Graph loadGraph(String vertexFilePath, String edgeFilePath) {
        Graph graph = new Graph();

        loadVertices(graph, vertexFilePath);
        loadEdges(graph, edgeFilePath);

        return graph;
    }

    private static void loadVertices(Graph graph, String filePath) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;

            reader.readLine();

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");

                int id = Integer.parseInt(parts[0].trim());
                String name = parts[1].trim();

                graph.addVertex(new Vertex(id, name));
            }

        } catch (IOException e) {
            System.out.println("Error reading vertices file: " + e.getMessage());
        }
    }

    private static void loadEdges(Graph graph, String filePath) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;

            reader.readLine(); //Skip header

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");

                int fromId = Integer.parseInt(parts[0].trim());
                int toId = Integer.parseInt(parts[1].trim());
                int weight = Integer.parseInt(parts[2].trim());

                graph.addEdge(
                        graph.getVertexById(fromId),
                        graph.getVertexById(toId),
                        weight
                );
            }

        } catch (IOException e) {
            System.out.println("Error reading edges file: " + e.getMessage());
        }
    }
}
