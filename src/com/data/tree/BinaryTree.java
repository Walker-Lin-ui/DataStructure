package com.data.tree;

import com.data.list.NodeQueue;
import com.data.list.Queue;

import java.security.PublicKey;

public class BinaryTree {

    private int n;
    /**
     * 记录树的根节点
     */
    private Node root;

    public BinaryTree() {
        n = 0;
        root = null;
    }

    public int size() {
        return n;
    }

    /**
     * 向树中插入一个键值对
     * @param key
     * @param value
     */
    public void put(Integer key, String value) {
        root = put(root, key, value);
    }

    /**
     * 向指定的树插入一个键值对，并返回添加键值对之后的新树
     * @param tree
     * @param key
     * @param value
     * @return
     */

    private Node put(Node tree, Integer key, String value) {
        if(tree == null) {
            // 直接把新节点当成根节点使用即可
            n++;
            return new Node(null, null, key, value);
        }
        if(key < tree.key) {
            tree.left = put(tree.left, key ,value);
        }else if(key > tree.key) {
            tree.right = put(tree.right, key, value);
        }else {
            tree.value = value;
        }
        return tree;
    }

    /**
     * 根据key从树中查找值
     * @param key
     * @return
     */
    public String get(Integer key) {
        return get(root, key);
    }

    /**
     * 根据key从tree中找值
     * @param tree
     * @param key
     * @return
     */
    private String get(Node tree, Integer key) {
        if(tree == null) {
            return null;
        }
        if(key > tree.key) {
            return get(tree.right, key);
        }else if(key < tree.key) {
            return get(tree.left, key);
        }else {
            return tree.value;
        }
    }

    /**
     * 删除指定的key
     * @param key
     */
    public void delete(Integer key) {
        root = delete(root, key);
    }

    /**
     * 删除指定tree上的key对应的键值对
     * @param tree
     * @param key
     * @return
     */
    private Node delete(Node tree, Integer key) {
        if(tree == null) {
            return null;
        }
        if(key > tree.key) {
            tree.right = delete(tree.right, key);
        }else if(key < tree.key) {
            tree.left = delete(tree.left, key);
        }else {
            // 找到被删元素了
            // 1. 如果当前节点的右子树不存在，则直接返回当前节点的左子节点
            if(tree.right == null) {
                n--;
                Node left = tree.left;
                tree.left = null;
                return left;
            }
            // 2. 如果当前节点在左子树不存在，则直接返回当前节点的右子节点
            if(tree.left == null) {
                n--;
                Node right = tree.right;
                tree.right = null;
                return right;
            }
            // 3. 当前节点的左右子树都存在
            // 3.1 找到右子树中最小的节点 minNode
            Node midNode = tree.right;
            // 3.2 删除右子树中最小的节点，这里不能直接在minNode上操作，而是要重新找最小节点并操作
            Node node = tree.right;
            while (node.left != null) {
                if(node.left.left == null) {
                    // 当前的node是最小节点的父节点
                    Node left = node.left;
                    node.left = null;
                    midNode = left;
                    break;
                }else {
                    node = node.left;
                }
            }
            // 到这里，被删除节点右子树的最小节点minNode就找到了
            // 3.3 让被删除节点的左子树成为minNode的左子树，被删除节点的右子树称呼为minNode的右子树
            midNode.left = tree.left;
            midNode.right = tree.right;
            tree.left = null;
            tree.right = null;
            // 3.4 让被删除节点的父节点指向minNode
            tree = midNode;
            n--;
        }
        return tree;
    }


    public static class Node {
        private Node left;
        private Node right;
        /**
         * 以key-value形式存储数据更加灵活，方便存储一些不好去比较的数据
         */
        private Integer key;
        private String value;

        public Node(Node left, Node right, Integer key, String value) {
            this.left = left;
            this.right = right;
            this.key = key;
            this.value = value;
        }
    }

    public Integer minKey() {
        if(root == null) {
            return null;
        }
        Node minNode = root;
        while (minNode.left != null) {
            minNode = minNode.left;
        }
        return minNode.key;
    }
    public Integer maxKey() {
        if(root == null) {
            return null;
        }
        Node maxNode = root;
        while (maxNode.right != null) {
            maxNode = maxNode.right;
        }
        return maxNode.key;
    }

    /**
     * 前序遍历
     * @return
     */
    public Queue preErgodic() {
        Queue keys = new Queue();
        preErgodic(root, keys);
        return keys;
    }

    private void preErgodic(Node tree, Queue keys) {
        if(tree == null) {
            return;
        }
        // 1. 把当前节点的key放入到队列中
        keys.enqueue(tree.key + "");
        // 2. 如果当前节点的左子树不为空，就递归遍历左子树
        if(tree.left != null) {
            preErgodic(tree.left, keys);
        }
        // 3. 如果当前节点的右子树不为空，就递归遍历右子树
        if(tree.right != null) {
            preErgodic(tree.right, keys);
        }
    }
    /**
     * 中序遍历
     * @return
     */
    public Queue midErgodic() {
        Queue keys = new Queue();
        midErgodic(root, keys);
        return keys;
    }

    private void midErgodic(Node tree, Queue keys) {
        if(tree == null) {
            return;
        }
        // 1.遍历当前节点的左子树
        if(tree.left != null) {
            midErgodic(tree.left, keys);
        }
        // 2.把当前节点放到队列中
        keys.enqueue(tree.key + "");
        // 3.遍历当前节点的右子树
        if(tree.right != null) {
            midErgodic(tree.right, keys);
        }
    }
    /**
     * 后序遍历
     * @return
     */
    public Queue afterErgodic() {
        Queue keys = new Queue();
        afterErgodic(root, keys);
        return keys;
    }

    private void afterErgodic(Node tree, Queue keys) {
        if(tree == null) {
            return;
        }
        if(tree.left != null) {
            afterErgodic(tree.left, keys);
        }
        if(tree.right != null) {
            afterErgodic(tree.right, keys);
        }
        keys.enqueue(tree.key + "");
    }

    /**
     * 层序遍历
     * @return
     */
    public Queue layerErgodic() {
        // 用于遍历时调度树节点
        NodeQueue nodes = new NodeQueue();
        // 遍历之后出列的节点存到这里
        Queue keys = new Queue();
        // 将根节点存到队列中
        nodes.enqueue(root);
        while (!nodes.isEmpty()) {
            // 当前节点出列
            Node currentNode = nodes.dequeue();
            // 把该节点放到keys中
            keys.enqueue(currentNode.key + "");
            // 如果左子树不为空，就把左节点放到队列中
            if(currentNode.left != null) {
                nodes.enqueue(currentNode.left);
            }
            if(currentNode.right != null) {
                nodes.enqueue(currentNode.right);
            }
        }
        return keys;
    }

    /**
     * 计算整棵树的最大深度
     * @return
     */
    public int maxDepth() {
        return maxDepth(root);
    }

    private int maxDepth(Node tree) {
        // 1.根节点是空，最大深度是0
        if(tree == null) {
            return 0;
        }
        int leftMax = 0;
        int rightMax = 0;
        // 计算左子树和右子树的最大深度
        if(tree.left != null) {
            leftMax = maxDepth(tree.left);
        }
        if(tree.right != null) {
            rightMax = maxDepth(tree.right);
        }
        // 二者的较大者+1就是当前树的最大深度
        int max = leftMax > rightMax ? leftMax + 1:rightMax + 1;
        return max;
    }

    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();
        tree.put(5, "1");
        tree.put(2, "1");
        tree.put(7, "1");
        tree.put(1, "1");
        tree.put(4, "1");
        tree.put(6, "1");
        tree.put(8, "1");
        tree.put(3, "1");
        Queue pre = tree.preErgodic();
        Queue mid = tree.midErgodic();
        Queue after = tree.afterErgodic();
        Queue layer = tree.layerErgodic();
        System.out.println(tree.maxDepth());
    }

//    public static void main(String[] args) {
//        BinaryTree tree = new BinaryTree();
//        tree.put(20, "张三");
//        tree.put(10, "李四");
//        tree.put(30, "王五");
//        tree.put(5, "赵六");
//        tree.put(15, "田七");
//        tree.put(1, "刘八");
//        tree.put(6, "李九");
//        tree.put(13, "迪丽热巴");
//        tree.put(19, "古力娜扎");
//        tree.put(11, "马尔扎哈");
//        tree.put(14, "真皮沙发");
//        System.out.println(tree.minKey());
//        System.out.println(tree.maxKey());
//        System.out.println(tree.size());
//        System.out.println(tree.get(19));
//        System.out.println(tree.get(13));
//        tree.delete(10);
//        System.out.println(tree.size());
//    }

}
