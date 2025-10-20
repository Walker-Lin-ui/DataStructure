package com.data.graph;

import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class EdgeWeightedDigraph {

    private int v;
    private int e;
    private Queue[] adj;

    public EdgeWeightedDigraph(int v) {
        this.v = v;
        this.e = 0;
        this.adj = new LinkedBlockingQueue[v];
        for (int i = 0; i < adj.length; i++) {
            adj[i] = new LinkedBlockingQueue();
        }
    }

    public int V() {
        return v;
    }

    public int E() {
        return e;
    }

    public void addEdge(DirectedEdge edge) {
        int v = edge.from();
        adj[v].offer(edge);
        e++;
    }

    public Queue adj(int v) {
        return adj[v];
    }


    /**
     * 获取最小生成树的所有的边
     * @return
     */
    public Queue edges() {
        Queue edges = new ArrayBlockingQueue(v);
        for (int i = 0; i < this.v; i++) {
            for (Object o : adj[v]) {
                DirectedEdge edge = (DirectedEdge) o;
                edges.offer(edge);
            }
        }
        return edges;
    }

}
