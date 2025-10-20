package com.data.graph;

import java.util.Stack;

public class TopoLogical {

    private Stack order;

    public TopoLogical(Digraph g) {
        DirectedCycle cycle = new DirectedCycle(g);
        if(!cycle.hasCycle()) {
            DepthFirsOrder depthFirsOrder = new DepthFirsOrder(g);
            order = depthFirsOrder.reversePost();
        }
    }

    public boolean isCycle() {
        return order == null;
    }

    public Stack order() {
        return order;
    }

    public static void main(String[] args) {
        Digraph g = new Digraph(6);
        g.addEdge(0, 2);
        g.addEdge(3, 0);
        g.addEdge(2, 4);
        g.addEdge(4, 3);
        g.addEdge(4, 5);
        g.addEdge(1, 3);
        TopoLogical logical = new TopoLogical(g);
        if(logical.isCycle()) {
            System.out.println("有环，无法拓扑排序");
        }else {
            Stack stack = logical.order();
            while (!stack.isEmpty()) {
                System.out.println(stack.pop());
            }
        }
    }

}
