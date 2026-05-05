/*
Jake Dunn
RAM ID: R02163731

I certify that this submission is my own original work, with the assistance of ChatGPT.
 */

package com.jakedunn.graphapp;

import com.jakedunn.graphapp.algorithms.Dijkstra;
import com.jakedunn.graphapp.algorithms.Prim;
import com.jakedunn.graphapp.model.Graph;
import com.jakedunn.graphapp.model.Vertex;
import com.jakedunn.graphapp.util.CSVLoader;

public class Main {
    public static void main(String[] args) {
        String vertexFile = "src/data/vertices.csv";
        String edgeFile = "src/data/edges.csv";

        Graph graph = CSVLoader.loadGraph(vertexFile, edgeFile);

        graph.printVertices();
        System.out.println();
        graph.printEdges();

        Vertex start = graph.getVertexById(0); //Warehouse

        Dijkstra.run(graph, start);

        System.out.println();

        Prim.run(graph, start);
    }
}
