package com.data.list;

import com.data.tree.BinaryTree;

public class NodeQueue {

    private int n;
    /**
     * 队列底部
     */
    private Node head;

    /**
     * 队列顶部
     */
    private Node last;

    public NodeQueue() {
        n = 0;
        head = new Node(null, null);
        last = null;
    }

    /**
     * 判断是否为空
     * @return
     */
    public boolean isEmpty() {
        return n==0;
    }

    public int size() {
        return n;
    }


    /**
     * 入列
     * @param t
     */
    public void enqueue(BinaryTree.Node t) {
        if(last == null) {
            // 首次入列
            last = new Node(t, null);
            head.next = last;
        }else {
            Node old = last;
            Node node = new Node(t, null);
            old.next = node;
            last = node;
        }
        n++;
    }

    /**
     * 出列操作
     * @return
     */
    public BinaryTree.Node dequeue() {
        if(isEmpty()) {
            return null;
        }
        Node first = head.next;
        head.next = first.next;
        first.next = null;
        n--;
        // 删除完毕后，如果成了空队列，就把last置为null
        if(isEmpty()) {
            last = null;
        }
        return first.item;
    }

    private static class Node {
        public BinaryTree.Node item;
        public Node next;

        public Node(BinaryTree.Node item, Node next) {
            this.item = item;
            this.next = next;
        }
    }

}
