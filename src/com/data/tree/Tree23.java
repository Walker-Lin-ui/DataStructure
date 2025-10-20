package com.data.tree;

import com.sun.source.tree.Tree;

public class Tree23 {

    private Node root;

    private int n;

    public Tree23() {
        root = new Node();
        n = 0;
    }

    public int size() {
        return n;
    }
    public boolean isEmpty() {
        return n == 0;
    }

    /**
     * 根据key找值
     * @param key
     * @return
     */
    public String find(Integer key) {
        Node currentNode = root;
        int childNum;
        while (true) {
            if((childNum = currentNode.findItem(key)) != -1) {
                // 根据key从当前节点中遍历查找，如果查到了，返回结果索引就不是-1
                return currentNode.itemDatas[childNum].value;
            }else if(currentNode.isLeaf()) {
                // 当前结点不是要查找的节点，且没有子节点
                return null;
            }else {
                currentNode = getNextChild(currentNode, key);
            }
        }
    }

    /**
     * 根据key获取node的下一个节点
     * @param node
     * @param key
     * @return
     */
    private Node getNextChild(Node node, Integer key) {
        for (int i = 0; i < node.getItemNum(); i++) {
            Data data = node.getData(i);
            // 遍历当前节点所有的数据
            // 如果遍历到的data的key比传入的小，说明还在右边，继续遍历
            // 换句话说，只要比它大或者相等，就找到位置了
            if(data.key.equals(key)) {
                return node;
            }else if(data.key > key) {
                return node.getChild(i);
            }
        }
        // 没有找到，直接返回右子节点
        return node.getChild(node.getItemNum());
    }

    /**
     * 插入键值对到2-3查找树
     * @param key
     * @param value
     */
    public void insert(Integer key, String value) {
        // 创建数据对象
        Data data = new Data(key, value);
        // 查找节点应存到的位置
        Node currentNode = root;
        while (true) {
            if(currentNode.isLeaf()) {
                break;
            }else {
                currentNode = getNextChild(currentNode, key);
                // 获取下一个节点后，遍历这个节点的所有数据，防止key已经存在
                for (int i = 0; i < currentNode.getItemNum(); i++) {
                    if(currentNode.getData(i).key.equals(key)) {
                        currentNode.getData(i).value = value;
                        return;
                    }
                }
            }
        }
        // 遍历完毕后，currentNode会停留在待插入的叶子节点的位置
        // 如果待插入的节点已经满了，就执行3-结点插入
        if(currentNode.isFull()) {
            split(currentNode, data);
        }else {
            currentNode.insertData(data);
        }
    }

    /**
     * 裂变方法，用于裂变节点
     * @param node
     * @param data
     */
    private void split(Node node, Data data) {
        Node parent = node.getParent();
        // 存放最大节点
        Node maxNode = new Node();
        // 存放中间节点
        Node midNode = new Node();
        if(data.key < node.getData(0).key) {
            // 插入的元素在节点最左边
            maxNode.insertData(node.removeItem());
            midNode.insertData(node.removeItem());
            node.insertData(data);
        }else if(data.key < node.getData(1).key) {
            // 结余0和1之间
            maxNode.insertData(node.removeItem());
            midNode.insertData(data);
            // 此时node只有一个元素，正好是左节点
//            node.insertData(node.removeItem());
        }else {
            // 插入的元素大于所有的data
            maxNode.insertData(data);
            midNode.insertData(node.removeItem());
        }
        // 特例：如果node就是根节点，此时，让midNode成新的根节点
        if(node == root) {
            root = midNode;
        }
        // 该流程走完后，node是最左边的节点，mid是中间节点，max是右边节点
        midNode.connectChild(0, node);
        midNode.connectChild(1, maxNode);
        connectNode(parent, midNode);
    }

    /**
     * 将node链接到父节点
     * @param parent
     * @param node
     */
    private void connectNode(Node parent, Node node) {
        if(node == root) {
            return;
        }
        // 获取到要合并节点的最左边的数据
        Data data = node.getData(0);
        // 父节点是3-结点
        if(parent.isFull()) {
            Node gParent = parent.getParent();
            // 新的结点，构造分裂结点在这里进行，最后替换父节点即可
            Node newNode = new Node();
            Node temp1, temp2;
            Data itemData;
            // 待插入节点在左边
            if(data.key < parent.getData(0).key) {
                temp1 = parent.disconnectChild(1);
                temp2 = parent.disconnectChild(2);
                newNode.connectChild(0, temp1);
                newNode.connectChild(1, temp2);
                newNode.insertData(parent.removeItem());
                parent.connectChild(0, node);
                parent.connectChild(1, newNode);
            }else if(data.key < parent.getData(1).key) {
                // 待插入节点在中间
                temp1 = parent.disconnectChild(0);
                temp2 = parent.disconnectChild(2);
                // 临时节点
                Node tempNode = new Node();
                newNode.insertData(parent.removeItem());
                newNode.connectChild(0, node.disconnectChild(1));
                newNode.connectChild(1, temp2);

                tempNode.insertData(parent.removeItem());
                tempNode.connectChild(0, temp1);
                tempNode.connectChild(1, node.disconnectChild(0));

                parent.insertData(node.removeItem());
                parent.connectChild(0, tempNode);
                parent.connectChild(1, newNode);
            }else {
                // 待插入节点在右边
                itemData = parent.removeItem();
                newNode.insertData(parent.removeItem());
                newNode.connectChild(0, parent.disconnectChild(0));
                newNode.connectChild(1, parent.disconnectChild(1));
                parent.disconnectChild(2);

                parent.insertData(itemData);
                parent.connectChild(0, newNode);
                parent.connectChild(1, node);
            }
            connectNode(gParent, parent);
        }else {
            // 父节点3是2-结点
            if(data.key < parent.getData(0).key) {
                Node tempNode = parent.disconnectChild(1);
                parent.insertData(node.getData(0));
                parent.connectChild(1, node.disconnectChild(1));
                parent.connectChild(0, node.disconnectChild(0));
                parent.connectChild(2, tempNode);
            }else {
                parent.insertData(node.getData(0));
                parent.connectChild(1, node.disconnectChild(0));
                parent.connectChild(2, node.disconnectChild(1));
            }
        }
    }

    public void print() {
        root.print();
    }

    private static class Node {
        /**
         * 结点的阈值，最多可以临时有3个元素在一个结点
         */
        private static final int N = 3;

        /**
         * 该节点的父节点
         */
        private Node parent;

        /**
         * 结点的子节点数组，子节点有3个
         * 0代表左节点
         * 1代表中节点
         * 2代表右节点
         */
        private Node[] childrenNodes = new Node[N];

        /**
         * 结点保存的数据
         */
        private Data[] itemDatas = new Data[N - 1];

        /**
         * 结点保存的数据个数
         */
        private int itemNum = 0;

        /**
         * 输出数据
         */
        public void print() {
            for (int i = 0; i < itemNum; i++) {
                itemDatas[i].print();
            }
            System.out.println("/");
        }

        /**
         * 判断节点是否是叶子结点
         * 只有没有左子节点，就是叶子结点
         * @return
         */
        private boolean isLeaf() {
            return childrenNodes[0] == null;
        }

        /**
         * 判断节点存储数据是否已满
         * @return
         */
        private boolean isFull() {
            return itemNum == N - 1;
        }

        /**
         * 获取父节点
         * @return
         */
        private Node getParent() {
            return parent;
        }

        /**
         * 连接子节点
         * @param index 连接的位置，0代表左子树，1中子树，2右子树
         * @param child 要连接的节点
         */
        private void connectChild(int index, Node child) {
            childrenNodes[index] = child;
            if(child != null) {
                // 如果插入的节点不是null，指定一下父节点
                child.parent = this;
            }
        }

        /**
         * 解除该节点与指定节点之间的连线
         * @param index 连接的位置，0代表左子树，1中子树，2右子树
         * @return
         */
        private Node disconnectChild(int index) {
            Node temp = childrenNodes[index];
            childrenNodes[index] = null;
            return temp;
        }

        /**
         * 后去节点的左或右的键值对
         * @param index 0是左，1是右
         * @return
         */
        private Data getData(int index) {
            return itemDatas[index];
        }

        /**
         * 获取指定索引的字数
         * @param index 0左，1中，2右
         * @return
         */
        private Node getChild(int index) {
            return childrenNodes[index];
        }

        private int getItemNum() {
            return itemNum;
        }

        /**
         * 查找key在节点中的位置，如果不存在，则返回-1
         * @param key
         * @return
         */
        private int findItem(Integer key) {
            for (int i = 0; i < itemNum; i++) {
                if(itemDatas[i] == null) {
                    break;
                }else if(itemDatas[i].key.equals(key)) {
                    return i;
                }
            }
            return -1;
        }

        /**
         * 向节点插入键值对，前提是节点未满
         * @param data
         * @return
         */
        private int insertData(Data data) {
            itemNum++;
            for (int i = N-2; i >= 0 ; i--) {
                if(itemDatas[i] == null) {
                    continue;
                }else {
                    if(data.key < itemDatas[i].key) {
                       // 要插入的数据key小于当前key
                       // 当前key右移
                       itemDatas[i + 1] = itemDatas[i];
                    }else {
                        // 不小于，直接插入到右边
                        itemDatas[i + 1] = data;
                        return i + 1;
                    }
                }
            }
            itemDatas[0] = data;
            return 0;
        }

        /**
         * 删除最后一个键值对（有右边就移除右边，否则就移除左边）
         * @return
         */
        private Data removeItem() {
            for (int i = N-2; i >= 0 ; i--) {
                if(itemDatas[i] == null) {
                    continue;
                }else {
                    Data temp = itemDatas[i];
                    itemDatas[i] = null;
                    itemNum--;
                    return temp;
                }
            }
            return null;
        }


    }

    private static class Data {
        private Integer key;
        private String value;

        public Data(Integer key, String value) {
            this.key = key;
            this.value = value;
        }

        public void print() {
            System.out.println("/" + key + "---" + value);
        }

    }

    public static void main(String[] args) {
        Tree23 tree = new Tree23();
        tree.insert(1, "A");
        tree.insert(2, "B");
        tree.insert(3, "C");
        tree.insert(4, "D");
        tree.insert(5, "E");
        tree.insert(7, "G");
        tree.insert(6, "F");
    }


}
