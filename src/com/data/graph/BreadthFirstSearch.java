package com.data.graph;


import java.util.Queue;
import java.util.concurrent.LinkedBlockingDeque;

public class BreadthFirstSearch {
    /**
     * 索引代表订单，值代表当前顶点是否已经被搜索
     */
    private boolean[] marked;

    /**
     * 记录有多少个订单与S顶点相同
     */
    private int count;
    /**
     * 用来存储待搜索的邻接表的点
     */
    private Queue waitSearch;

    public BreadthFirstSearch(Graph g, int v) {
        marked = new boolean[g.V()];
        waitSearch = new LinkedBlockingDeque();
        bdf(g, v);
    }

    private void bdf(Graph g, int v) {
        // 把顶点放到队列中
        waitSearch.offer(v);
        while (!waitSearch.isEmpty()) {
            Integer wait = (Integer) waitSearch.poll();
            marked[wait] = true;
            System.out.println(wait);
            // 遍历wait顶点的邻接表，找到每一个顶点
            for (Object o : g.adj(wait)) {
                Integer w = (Integer) o;
                if(!marked[w] && !waitSearch.contains(w)) {
                    waitSearch.offer(w);
                }
            }
            count++;
        }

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
        BreadthFirstSearch search = new BreadthFirstSearch(graph, 5);
        System.out.println("======");
        System.out.println(search.count());
    }
}
