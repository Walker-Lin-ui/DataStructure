package com.data.graph;

import java.util.Queue;

public class DepthFirstSearch {

    /**
     * 索引代表订单，值代表当前顶点是否已经被搜索
     */
    private boolean[] marked;

    /**
     * 记录有多少个订单与S顶点相同
     */
    private int count;

    /**
     * 构造深度优先搜索对象，使用深度优先搜索出图g中s顶点所有想通的顶点
     * @param g
     * @param s
     */
    public DepthFirstSearch(Graph g, int s) {
        marked = new boolean[g.V()];
        dfs(g, s);
    }

    /**
     * 使用深度优先搜索，找出g图中与v顶点想通的所有顶点
     * @param g
     * @param v
     */
    private void dfs(Graph g, int v) {
        // 当前顶点表示为一搜索
        System.out.println(v);
        marked[v] = true;
        // 遍历v顶点的邻接表
        Queue queue = g.adj(v);
        for (Object o : queue) {
            Integer w = (Integer) o;
            // 如果顶点w没有被搜索过，就递归搜索
            if(!marked[w]) {
                dfs(g, w);
            }
        }
        count++;
    }

    public boolean marked(int w) {
        return marked[w];
    }

    public int count() {
        return count;
    }


    public static void main(String[] args) {
        Graph graph = new Graph(8);
        graph.addEdge(0, 1);
        graph.addEdge(0, 4);
        graph.addEdge(0, 2);
        graph.addEdge(1, 2);
        graph.addEdge(2, 3);
        graph.addEdge(3, 4);
        graph.addEdge(4, 3);
        graph.addEdge(5, 6);
        graph.addEdge(5, 7);
        DepthFirstSearch search = new DepthFirstSearch(graph, 5);
        System.out.println("======");
        System.out.println(search.count());
    }

}
