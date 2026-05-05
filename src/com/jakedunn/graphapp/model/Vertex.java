/*
Jake Dunn
RAM ID: R02163731

I certify that this submission is my own original work, with the assistance of ChatGPT.
 */

package com.jakedunn.graphapp.model;

public class Vertex {
    private int id;
    private String name;

    public Vertex(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override public String toString() {
        return id + " - " + name;
    }

}
