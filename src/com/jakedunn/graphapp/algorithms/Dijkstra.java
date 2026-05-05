/*
Jake Dunn
RAM ID: R02163731

I certify that this submission is my own original work, with the assistance of ChatGPT.
 */

package com.jakedunn.graphapp.algorithms;

import com.jakedunn.graphapp.model.Graph;
import com.jakedunn.graphapp.model.Vertex;
import com.jakedunn.graphapp.model.Edge;

import java.util.*;

public class Dijkstra {

    public static void run(Graph graph, Vertex start) {
        Map<Vertex, Integer> distance = new HashMap<>();
        Map<Vertex, Vertex> previous = new HashMap<>();
        Set<Vertex> visited = new HashSet<>();

        //Initialize Distance
        for (Vertex v : graph.getVertices()) {
            distance.put(v, Integer.MAX_VALUE);
            previous.put(v, null);
        }

        distance.put(start, 0);

        PriorityQueue<Vertex> pq = new PriorityQueue<>(Comparator.comparingInt(distance::get));
        pq.add(start);

        while (!pq.isEmpty()) {
            Vertex current = pq.poll();

            if (visited.contains(current)) continue;
            visited.add(current);

            for (Edge e : graph.getNeighbors(current)) {
                Vertex neighbor = e.getDestination();

                int newDist = distance.get(current) + e.getWeight();

                if (newDist < distance.get(neighbor)) {
                    distance.put(neighbor, newDist);
                    previous.put(neighbor, current);
                    pq.add(neighbor);
                }
            }
        }

        printResults(start, distance, previous);
    }

    private static void printResults(Vertex start,
                                     Map<Vertex, Integer> distance,
                                     Map<Vertex, Vertex> previous) {

        System.out.println("Shortest paths from " + start.getName() + ":\n");

        for (Vertex v : distance.keySet()) {
            System.out.print(start.getName() + " -> " + v.getName() + " | ");

            if (distance.get(v) == Integer.MAX_VALUE) {
                System.out.println("No path");
                continue;
            }

            System.out.print("Distance: " + distance.get(v) + " | Path: ");

            printPath(v, previous);
            System.out.println();
        }
    }

    private static void printPath(Vertex target, Map<Vertex, Vertex> previous) {
        List<Vertex> path = new ArrayList<>();

        for (Vertex at = target; at != null; at = previous.get(at)) {
            path.add(at);
        }

        Collections.reverse(path);

        for (int i = 0; i < path.size(); i++) {
            System.out.print(path.get(i).getName());
            if (i < path.size() - 1) {
                System.out.print(" -> ");
            }
        }
    }


}
