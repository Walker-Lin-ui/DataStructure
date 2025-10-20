package com.data.graph;

import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

public class Digraph {

    private int v;
    private int e;
    private Queue[] adj;

    public Digraph(int v) {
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

    public void addEdge(int v, int w) {
        adj[v].offer(w);
        e++;
    }

    public Queue adj(int v) {
        return adj[v];
    }

    /**
     * 获取该图的反向图
     * @return
     */
    public Digraph reverse() {
        Digraph digraph = new Digraph(v);
        // 遍历所有的顶点，拿到每一个顶点
        for (int i = 0; i < v; i++) {
            // 拿到每个顶点的邻接表
            Queue queue = adj(v);
            for (Object o : queue) {
                Integer w = (Integer) o;
                digraph.addEdge(w, v);
            }
        }
        return digraph;
    }


}
