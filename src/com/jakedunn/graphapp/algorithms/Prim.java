/*
Jake Dunn
RAM ID: R02163731

I certify that this submission is my own original work, with the assistance of ChatGPT.
 */

package com.jakedunn.graphapp.algorithms;

import com.jakedunn.graphapp.model.Edge;
import com.jakedunn.graphapp.model.Vertex;
import com.jakedunn.graphapp.model.Graph;

import java.util.*;

public class Prim {

    public static void run(Graph graph, Vertex start) {
        Set<Vertex> visited = new HashSet<>();
        List<Edge> mstEdges = new ArrayList<>();
        PriorityQueue<Edge> pq = new PriorityQueue<>(Comparator.comparingInt(Edge::getWeight));

        visited.add(start);
        pq.addAll(graph.getNeighbors(start));

        int totalCost = 0;

        while (!pq.isEmpty() && mstEdges.size() < graph.getVertices().size() - 1) {
            Edge edge = pq.poll();
            Vertex next = edge.getDestination();

            if (visited.contains(next)) {
                continue;
            }

            visited.add(next);
            mstEdges.add(edge);
            totalCost += edge.getWeight();

            for (Edge neighborEdge : graph.getNeighbors(next)) {
                if (!visited.contains(neighborEdge.getDestination())) {
                    pq.add(neighborEdge);
                }
            }
        }

        printResults(mstEdges, totalCost);
    }

    private static void printResults(List<Edge> mstEdges, int totalCost) {
        System.out.println("Minimum Spanning Tree: ");
        System.out.println();

        for (Edge edge : mstEdges) {
            System.out.println(
                    edge.getSource().getName()
                            + " -- "
                            + edge.getDestination().getName()
                            + " : "
                            + edge.getWeight()
            );
        }

        System.out.println();
        System.out.println("Total minimum cost: " + totalCost);
    }
}
