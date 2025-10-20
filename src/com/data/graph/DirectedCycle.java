package com.data.graph;

public class DirectedCycle {

    private boolean[] marked;

    private boolean hasCycle;

    /**
     * 索引代表顶点，使用栈的思想
     * 记录当前顶点是否已经处于正在搜索的有向路径上
     */
    private boolean[] onStack;

    public DirectedCycle(Digraph g) {
        marked = new boolean[g.V()];
        onStack = new boolean[g.V()];
        this.hasCycle = false;
        // 遍历搜索途中的每一个顶点
        for (int i = 0; i < g.V(); i++) {
            if(!marked[i]) {
                dfs(g, i);
            }
        }
    }

    /**
     * 基于深度优先搜索，检测图G中是否有环
     * @param g
     * @param v
     */
    private void dfs(Digraph g, int v) {
        // 当前顶点标记为一搜索
        marked[v] = true;
        // 当前顶点进栈
        onStack[v] = true;
        // 遍历顶点v的邻接表，得到每一个顶点
        for (Object o : g.adj(v)) {
            Integer w = (Integer) o;
            if(!marked[w]) {
                dfs(g, w);
            }
            // 如果已经被搜索过，就查看w是否在栈中，如果是，则说明有环，修改hasCycle标记，并结束
            if(onStack[w]) {
                hasCycle = true;
                return;
            }
        }
        // 搜索完毕后，让当前顶点出栈
        onStack[v] = false;
    }

    public boolean hasCycle() {
        return hasCycle;
    }

    public static void main(String[] args) {
        Digraph g = new Digraph(5);
        g.addEdge(3, 0);
        g.addEdge(0, 2);
        g.addEdge(2, 1);
        g.addEdge(1, 0);
        g.addEdge(1, 4);
        DirectedCycle cycle = new DirectedCycle(g);
        System.out.println(cycle.hasCycle());
    }

}
