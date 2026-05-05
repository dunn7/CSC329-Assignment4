/*
Jake Dunn
RAM ID: R02163731

I certify that this submission is my own original work, with the assistance of ChatGPT.
 */

package com.jakedunn.graphapp.model;

import java.util.*;

public class Graph {
    private List<Vertex> vertices;
    private List<Edge> edges;
    private Map<Vertex, List<Edge>> adjacencyList;

    public Graph() {
        vertices = new ArrayList<>();
        edges = new ArrayList<>();
        adjacencyList = new HashMap<>();
    }

    public void addVertex(Vertex v) {
        vertices.add(v);
        adjacencyList.put(v, new ArrayList<>());
    }

    public void addEdge(Vertex source, Vertex destination, int weight) {
        Edge e = new Edge(source, destination, weight);
        edges.add(e);

        //Undirected Graph
        adjacencyList.get(source).add(new Edge(source, destination, weight));
        adjacencyList.get(destination).add(new Edge(destination, source, weight));

    }

    public Vertex getVertexById(int id) {
        for (Vertex v : vertices) {
            if (v.getId() == id) {
                return v;
            }
        }
        return null;
    }

    public List<Edge> getNeighbors(Vertex v) {
        return adjacencyList.get(v);
    }

    public List<Vertex> getVertices() {
        return vertices;
    }

    public List<Edge> getEdges() {
        return edges;
    }

    public void printVertices() {
        System.out.println("Vertices: ");
        for (Vertex v : vertices) {
            System.out.println(v);
        }
    }

    public void printEdges() {
        System.out.println("Edges: ");
        for (Edge e : edges) {
            System.out.println(e);
        }

        System.out.println();
    }
}
