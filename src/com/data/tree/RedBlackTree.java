package com.data.tree;

import com.sun.source.tree.Tree;

public class RedBlackTree {

    private Node root;

    private int n;

    private static final boolean RED = true;
    private static final boolean BLACK = false;

    public RedBlackTree() {
        n = 0;
    }

    /**
     * 判断当前节点的父指向连接是否为红色
     * @param node
     * @return
     */
    private boolean isRed(Node node) {
        if(node == null) {
            return BLACK;
        }
        return node.color == RED;
    }

    /**
     * 左旋调整
     * @param h
     * @return
     */
    private Node rotateLeft(Node h) {
        // 获取当前节点的右节点
        Node x = h.right;
        // 拿到x的左节点，这个节点会变成h的右节点
        Node xLeft = x.left;
        // 让x的左节点变成h的右节点
        h.right = xLeft;
        // 让h成为x的左节点
        x.left = h;
        // 让x的color变成h的color
        x.color = h.color;
        // 让h的color变成红色
        h.color = RED;
        // 返回的是父节点的新的子节点，因为左旋操作会改变h和x的父子级关系
        return x;
    }

    private Node rotateRight(Node h) {
        // 拿到h的左节点
        Node x = h.left;
        // 拿到h的右节点，这个节点会变成h的左节点
        Node xRight = x.right;
        // 让x的右节点变成h的左节点
        h.left = xRight;
        // 让h成为x的右子节点
        x.right = h;
        // 让x的color变成h的color
        x.color = h.color;
        // 让h的color变成红色
        h.color = RED;
        return x;
    }

    /**
     * 变色
     * @param h
     */
    private void flipColors(Node h) {
        // 左右结点变成黑色
        h.left.color = BLACK;
        h.right.color = BLACK;
        // 连接h的连线变成红色
        h.color = RED;
    }

    public int size() {
        return n;
    }

    /**
     * 根据key找值
     * @param key
     * @return
     */
    public String get(Integer key) {
        return get(root, key);
    }

    private String get(Node x, Integer key) {
        if(x == null) {
            return null;
        }
        if(key < x.key) {
            return get(x.left, key);
        }else if(key > x.key) {
            return get(x.right, key);
        }else {
            return x.value;
        }
    }

    public void put(Integer key, String value) {
        root = put(root, key, value);
        root.color = BLACK;
    }

    public Node put(Node h, Integer key, String value) {
        if(h == null) {
            n++;
            return new Node(null, null, key, value, RED);
        }
        if(key < h.key) {
            h.left = put(h.left, key, value);
        }else if(key > h.key) {
            h.right = put(h.right, key, value);
        }else {
            h.value = value;
        }
        // 如果当前节点的右节点是红色，且左节点是黑色，左旋
        if(isRed(h.right) && !isRed(h.left)) {
            h = rotateLeft(h);
        }
        // 如果当前节点的左节点是红色，且左节点的左节点也是红色，右旋
        if(isRed(h.left) && isRed(h.left.left)) {
            h = rotateRight(h);
        }
        // 如果左右结点都是红色，就变色
        if(isRed(h.left) && isRed(h.right)) {
            flipColors(h);
        }
        return h;
    }

    public void putBinary(Integer key, String value, boolean color) {
        root = putBinary(root, key, value, color);
    }

    public Node putBinary(Node h, Integer key, String value, boolean color) {
        if(h == null) {
            n++;
            return new Node(null, null, key, value, color);
        }
        if(key < h.key) {
            h.left = putBinary(h.left, key, value, color);
        }else if(key > h.key) {
            h.right = putBinary(h.right, key, value, color);
        }else {
            h.value = value;
        }
        return h;
    }


    private static class Node {
        public Node left;
        public Node right;

        public Integer key;

        public String value;

        public boolean color;

        public Node(Node left, Node right, Integer key, String value, boolean color) {
            this.left = left;
            this.right = right;
            this.key = key;
            this.value = value;
            this.color = color;
        }
    }

    public static void main(String[] args) {
        RedBlackTree tree = new RedBlackTree();
        tree.put(10, "S");
        tree.putBinary(12, "O", false);
        tree.put(8, "E");
        tree.putBinary(9, "F", false);
        tree.put(5, "A");
    }
}
