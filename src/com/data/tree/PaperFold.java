package com.data.tree;

import com.data.list.Queue;

public class PaperFold {

    public static void main(String[] args) {
        Node node = initTree(3);
        print(node);
    }


    private static void print(Node tree) {
        if(tree == null) {
            return;
        }
        // 1.遍历当前节点的左子树
        if(tree.left != null) {
            print(tree.left);
        }
        // 2.把当前节点放到队列中
        System.out.print(tree.value + ", ");
        // 3.遍历当前节点的右子树
        if(tree.right != null) {
            print(tree.right);
        }
    }
    /**
     * 构建深度为n的折痕树
     * @param n
     * @return
     */
    private static Node initTree(int n) {
        // 根节点
        Node root = null;
        for (int i = 0; i < n; i++) {
            if(i == 0) {
                // 第一次对折，直接创建根节点
                root = new Node(null, null, "down");
            }else {
                // 不是第一次
                // 使用层序遍历，只要遍历到叶子结点，就增加左右结点即可
                PaperQueue queue = new PaperQueue();
                queue.enqueue(root);
                while (!queue.isEmpty()) {
                    Node node = queue.dequeue();
                    // 取出当前元素的左右结点
                    Node left = node.left;
                    Node right = node.right;
                    // 如果左节点不为空，且右节点不为空就添加到队列中
                    if(left != null && right != null) {
                        queue.enqueue(left);
                        queue.enqueue(right);
                    }
                    // 如果左右结点都是空，就给该节点构建左节点和右节点
                    if(left == null && right == null) {
                        node.left = new Node(null, null, "down");
                        node.right = new Node(null, null, "up");
                    }
                }
            }
        }
        return root;
    }



    public static class Node {
        private Node left;
        private Node right;
        private String value;

        public Node(Node left, Node right, String value) {
            this.left = left;
            this.right = right;
            this.value = value;
        }
    }
}
