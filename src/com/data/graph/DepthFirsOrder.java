package com.data.graph;

import java.util.Stack;

public class DepthFirsOrder {

    private boolean[] marked;
    /**
     * 使用栈结构存放顶点序列
     */
    private Stack reversePost;

    public DepthFirsOrder(Digraph g) {
        marked = new boolean[g.V()];
        reversePost = new Stack();
        for (int i = 0; i < g.V(); i++) {
            if(!marked[i]) {
                dfs(g, i);
            }
        }
    }

    /**
     * 基于深度优先搜索，生成顶点线性序列
     * @param g
     * @param i
     */
    private void dfs(Digraph g, int v) {
        marked[v] = true;
        for (Object o : g.adj(v)) {
            Integer w = (Integer) o;
            if(!marked[w]) {
                dfs(g, w);
            }
        }
        reversePost.push(v);
    }

    public Stack reversePost() {
        return reversePost;
    }

    public static void main(String[] args) {
        Digraph g = new Digraph(6);
        g.addEdge(0, 2);
        g.addEdge(0, 3);
        g.addEdge(2, 4);
        g.addEdge(3, 4);
        g.addEdge(4, 5);
        g.addEdge(1, 3);
        DepthFirsOrder order = new DepthFirsOrder(g);
        Stack stack = order.reversePost;
        while (!stack.isEmpty()) {
            System.out.println(stack.pop());
        }
    }

}
