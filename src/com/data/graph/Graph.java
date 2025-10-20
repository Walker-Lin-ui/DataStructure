package com.data.graph;


import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.LinkedBlockingQueue;

public class Graph {

    /**
     * 顶点数量
     */
    private int v;

    /**
     * 边数量
     */
    private int e;

    private Queue[] adj;

    public Graph(int v) {
        this.v = v;
        this.e = 0;
        this.adj = new Queue[v];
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

    /**
     * 向图中添加一条边 v-w
     * @param v
     * @param w
     */
    public void addEdge(int v, int w) {
        // 把w添加到v的链表中，这样顶点v就多了一个相邻点w
        adj[v].add(w);
        // 同理
        adj[w].add(v);
        e++;
    }

    public Queue adj(int v) {
        return adj[v];
    }


    public static void main(String[] args) {
        Graph graph = new Graph(5);
        graph.addEdge(0, 1);
        graph.addEdge(0, 4);
        graph.addEdge(0, 2);
        graph.addEdge(1, 2);
        graph.addEdge(2, 3);
        graph.addEdge(3, 4);
        graph.addEdge(4, 3);

    }

}
