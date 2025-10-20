package com.data.graph;

import com.data.queue.IndexMinPriorityQueue;

import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

public class DijkstraSp {

    /**
     * 索引代表顶点，值表示从顶点s到当前顶点的最短路径上的最后一条边
     */
    private DirectedEdge[] edgeTo;

    /**
     * 索引代表顶点，值从顶点s到当前顶点的最短路径的总权重
     */
    private double[] distTo;

    /**
     * 存放树中顶点与非树中顶点之间的有效横切边
     */
    private IndexMinPriorityQueue pq;

    /**
     * 根据一副加权有向图g和顶点s创建一个计算顶点为s的最短路径树对象
     * @param g
     * @param s
     */
    public DijkstraSp(EdgeWeightedDigraph g, int s) {
        this.edgeTo = new DirectedEdge[g.V()];
        this.distTo = new double[g.V()];
        for (int i = 0; i < distTo.length; i++) {
            distTo[i] = Double.POSITIVE_INFINITY;
        }
        this.pq = new IndexMinPriorityQueue(g.V());
        distTo[s] = 0.0;
        pq.insert(s, 0.0);
        while (!pq.isEmpty()) {
            relax(g, pq.delMin());
        }
    }

    /**
     * 松弛图g中的顶点v
     * @param g
     * @param v
     */
    private void relax(EdgeWeightedDigraph g, Integer v) {
        // 松弛顶点v就是松弛顶点v邻接表中的每一条边
        for (Object o : g.adj(v)) {
            DirectedEdge e = (DirectedEdge) o;
            // 获取edge的终点
            int w = e.to();
            // 起点s到w的权重是否大于起点s到顶点v的权重+边e的权重如果大于，则修改s-w的路径
            // 并修改distTo[v] = distTo[v] + e.weight()
            if(distTo[w] > distTo[v] + e.weight()) {
                distTo[w] = distTo[v] + e.weight();
                edgeTo[w] = e;
                if(pq.contains(w)) {
                    pq.changeItem(w, distTo[w]);
                }else {
                    pq.insert(w, distTo[w]);
                }
            }
        }
    }

    public double distTo(int v) {
        return distTo[v];
    }

    /**
     * 判断从顶点s到顶点v是否可达
     * @param v
     * @return
     */
    public boolean hasPathTo(int v) {
        return distTo[v] < Double.POSITIVE_INFINITY;
    }

    /**
     * 查询从起点s到顶点v的最短路径中的所有的边
     * @param v
     * @return
     */
    public Queue pathTo(int v) {
        if (!hasPathTo(v)) {
            return null;
        }
        Queue edges = new ArrayBlockingQueue(distTo.length);
        DirectedEdge e = null;
        while (true) {
            e = edgeTo[v];
            if(e == null) {
                break;
            }
            edges.offer(e);
            v = e.from();
        }
        return edges;
    }

    public static void main(String[] args) {
        EdgeWeightedDigraph g = new EdgeWeightedDigraph(8);
        g.addEdge(new DirectedEdge(4,5,0.35));
        g.addEdge(new DirectedEdge(5,4,0.35));
        g.addEdge(new DirectedEdge(4,7,0.37));
        g.addEdge(new DirectedEdge(5,7,0.28));
        g.addEdge(new DirectedEdge(7,5,0.28));
        g.addEdge(new DirectedEdge(5,1,0.32));
        g.addEdge(new DirectedEdge(0,4,0.38));
        g.addEdge(new DirectedEdge(0,2,0.26));
        g.addEdge(new DirectedEdge(7,3,0.39));
        g.addEdge(new DirectedEdge(1,3,0.29));
        g.addEdge(new DirectedEdge(2,7,0.34));
        g.addEdge(new DirectedEdge(6,2,0.40));
        g.addEdge(new DirectedEdge(3,6,0.52));
        g.addEdge(new DirectedEdge(6,0,0.58));
        g.addEdge(new DirectedEdge(6,4,0.93));
        DijkstraSp sp = new DijkstraSp(g, 0);
        Queue queue = sp.pathTo(6);
        while (!queue.isEmpty()) {
            DirectedEdge edge = (DirectedEdge) queue.poll();
            int v = edge.from();
            int w = edge.to();
            double weight = edge.weight();
            System.out.println(v + "--" + w + ":" + weight);
        }
    }

}
