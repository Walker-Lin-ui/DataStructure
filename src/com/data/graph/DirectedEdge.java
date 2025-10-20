package com.data.graph;

public class DirectedEdge {

    private int v;
    private int w;
    /**
     * 边的权重
     */
    private double weight;

    public DirectedEdge(int v, int w, double weight) {
        this.v = v;
        this.w = w;
        this.weight = weight;
    }

    public double weight() {
        return weight;
    }

    public int from() {
        return v;
    }

    public int to() {
        return w;
    }

    public int compareTo(DirectedEdge that) {
        if(this.weight() > that.weight()) {
            return 1;
        }else if(this.weight() == that.weight()) {
            return 0;
        }else {
            return -1;
        }
    }

}
