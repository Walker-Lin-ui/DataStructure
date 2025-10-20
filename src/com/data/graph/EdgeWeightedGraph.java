package com.data.graph;

import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class EdgeWeightedGraph {


    /**
     * 顶点数量
     */
    private int v;

    /**
     * 边数量
     */
    private int e;

    private Queue[] adj;


    public EdgeWeightedGraph(int v) {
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
     * 向图中添加一条边 edge
     * @param edge
     */
    public void addEdge(Edge edge) {
        int v = edge.either();
        int w = edge.other(v);
        // 把w添加到v的链表中，这样顶点v就多了一个相邻点w
        adj[v].add(edge);
        // 同理
        adj[w].add(edge);
        e++;
    }
    public Queue adj(int v) {
        return adj[v];
    }

    public Queue edges() {
        Queue edges = new ArrayBlockingQueue(adj.length);
        for (int i = 0; i < this.v; i++) {
            for (Object o : adj[v]) {
                Edge edge = (Edge) o;
                // 因为无向图中，每条边对象edge都会在两个顶点的邻接表中各出现一次
                // 为了不重复获取，暂定一个规则
                // 除了当前顶点v，再获取边e的另外一个顶点w，如果v<w则添加
                if(edge.other(v) < v) {
                    edges.offer(edge);
                }
            }
        }
        return edges;
    }


}
