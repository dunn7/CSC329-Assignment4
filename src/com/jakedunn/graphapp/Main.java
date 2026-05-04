package com.jakedunn.graphapp;

import com.jakedunn.graphapp.model.Graph;
import com.jakedunn.graphapp.util.CSVLoader;

public class Main {
    public static void main(String[] args) {
        String vertexFile = "src/data/vertices.csv";
        String edgeFile = "src/data/edges.csv";

        Graph graph = CSVLoader.loadGraph(vertexFile, edgeFile);

        graph.printVertices();
        System.out.println();
        graph.printEdges();
    }
}
