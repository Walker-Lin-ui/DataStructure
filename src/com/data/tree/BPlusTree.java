package com.data.tree;

import java.util.ArrayList;
import java.util.List;

public class BPlusTree {

    private BPlusNode root;
    /**
     * 阶数，M值
     */
    private int order;

    /**
     * 叶子结点头部
     */
    private BPlusNode head;

    private int height = 0;

    public BPlusTree(int order) {
        this.order = order;
        root = new BPlusNode(true, true);
        head = root;
    }

    public String get(String key) {
        return root.get(key);
    }

    public void insertOrUpdate(String key, String value) {
        root.insertOrUpdate(key, value, this);
    }

    public void printBPlusTree() {
        root.printBPlusTree(0);
    }



    private static class BPlusNode {
        private boolean isLeaf;
        private boolean isRoot;
        private BPlusNode parent;
        /**
         * 叶节点的前节点
         */
        private BPlusNode previous;

        /**
         * 叶节点的后节点
         */
        private BPlusNode next;

        private List<Entry> entries;

        private List<BPlusNode> children;

        public BPlusNode(boolean isLeaf) {
            this.isLeaf = isLeaf;
            entries = new ArrayList<>();
            if(!isLeaf) {
                children = new ArrayList<>();
            }
        }

        public BPlusNode(boolean isLeaf, boolean isRoot) {
            this(isLeaf);
            this.isRoot = isRoot;
        }

        /**
         * 根据key查值
         * @param key
         * @return
         */
        public String get(String key) {
            // 如果是叶子结点
            if(isLeaf) {
                int low = 0;
                int high = entries.size() - 1;
                int mid;
                while (low <= high) {
                    mid = (low + high) / 2;
                    int com = entries.get(mid).key.compareTo(key);
                    if(com == 0) {
                        return entries.get(mid).value;
                    }else if(com > 0) {
                        high = mid - 1;
                    }else {
                        low = mid + 1;
                    }
                }
            }
            // 如果传入的key小于节点最左边的key，就在第一个子节点继续搜索
            if(key.compareTo(entries.get(0).key) < 0) {
                return children.get(0).get(key);
            }else if(key.compareTo(entries.get(entries.size() - 1).key) >= 0) {
                // 如果key大于等于最右边的key，就在最后一个子节点继续搜素
                return children.get(children.size() - 1).get(key);
            }else {
                // 沿着比key大的第一个子节点继续搜索
                int low = 0;
                int high = entries.size() - 1;
                int mid;
                while (low <= high) {
                    mid = (low + high) / 2;
                    int com = entries.get(mid).key.compareTo(key);
                    if(com == 0) {
                        return entries.get(mid).value;
                    }else if(com > 0) {
                        high = mid - 1;
                    }else {
                        low = mid + 1;
                    }
                }
                return children.get(low).get(key);
            }
        }

        public void insertOrUpdate(String key, String value, BPlusTree tree) {
            if(isLeaf) {
                // 判断是否分裂，不需要分裂，则直接插入或更新
                if(contains(key) != -1 | entries.size() < tree.order - 1) {
                    // key存在，且不需要分裂
                    insertOrUpdate(key, value);
                    if(tree.height == 0) {
                        tree.height = 1;
                    }
                    return;
                }
                // 需要分裂的情况
                BPlusNode left = new BPlusNode(true);
                BPlusNode right = new BPlusNode(true);
                if(previous != null) {
                    previous.next = left;
                    left.previous = previous;
                }
                if(next != null) {
                    next.previous = right;
                    right.next = next;
                }
                // 当前节点没有上一个结点，是头结点
                if(previous == null) {
                    tree.head = left;
                }
                // 构造左右结点的关系
                left.next = right;
                right.previous = left;
                previous = null;
                next = null;
                // 复制原节点关键字到分裂出来的新节点
                copy2Nodes(key, value, left, right, tree);
                // 如果存在父节点
                if(parent != null) {
                    // 调整子父级关系
                    int index = parent.children.indexOf(this);
                    parent.children.remove(this);
                    parent.children.add(index, left);
                    left.parent = parent;
                    parent.children.add(index + 1, right);
                    right.parent = parent;
                    parent.entries.add(right.entries.get(0));
                    // 从父节点插入或更新
                    parent.updateInsert(tree);
                    parent = null;
                }else {
                    // 么有父节点
                    isRoot = false;
                    BPlusNode parent = new BPlusNode(false, true);
                    tree.root = parent;
                    left.parent = parent;
                    right.parent = parent;
                    parent.children.add(left);
                    parent.children.add(right);
                    parent.entries.add(right.entries.get(0));
                    entries = null;
                    children = null;
                }
                return;
            }
            // 不是叶子节点
            // 如果key小于节点最左边的key，沿着第一个子节点继续搜索
            if(key.compareTo(entries.get(0).key) < 0) {
                children.get(0).insertOrUpdate(key, value, tree);
            }else if(key.compareTo(entries.get(entries.size() - 1).key) >= 0) {
                // 如果key大于等于最右边的节点，则沿着最后一个子节点继续搜索
                children.get(entries.size()).insertOrUpdate(key, value, tree);
            }else {
                int low = 0;
                int high = entries.size() - 1;
                int mid = 0;
                while (low <= high) {
                    mid = (low + high) / 2;
                    int com = entries.get(mid).key.compareTo(key);
                    if(com == 0) {
                        children.get(mid).insertOrUpdate(key, value, tree);
                        break;
                    }else if(com < 0) {
                        low = mid + 1;
                    }else {
                        high = mid - 1;
                    }
                }
                if(low > high) {
                    children.get(low).insertOrUpdate(key, value, tree);
                }
            }



        }

        /**
         * 插入节点后中间节点的更新
         * @param tree
         */
        private void updateInsert(BPlusTree tree) {
            // 如果子节点数超出阶数，则需要分裂
            if(children.size() > tree.order) {
                // 分裂成左右两个节点
                BPlusNode left = new BPlusNode(false);
                BPlusNode right = new BPlusNode(false);
                // 计算一下分裂成后两个节点的长度
                int leftSize = (tree.order + 1) / 2;
                int rightSize = (tree.order + 1) / 2;
                // 复制子节点到分裂出来的新节点，并更新key
                for (int i = 0; i < leftSize; i++) {
                    left.children.add(children.get(i));
                    children.get(i).parent = left;
                }
                for (int i = 0; i < rightSize; i++) {
                    right.children.add(children.get(leftSize + i));
                    children.get(leftSize + i).parent = right;
                }
                for (int i = 0; i < leftSize - 1; i++) {
                    left.entries.add(entries.get(i));
                }
                for (int i = 0; i < rightSize - 1; i++) {
                    right.entries.add(entries.get(leftSize + i));
                }

                if(parent != null) {
                    // 调整子父级关系
                    int index = parent.children.indexOf(this);
                    parent.children.remove(this);
                    left.parent = parent;
                    right.parent = parent;
                    parent.children.add(index, left);
                    parent.children.add(index + 1, right);
                    parent.entries.add(index, entries.get(leftSize - 1));
                    entries = null;
                    children = null;
                    parent.updateInsert(tree);
                    parent = null;
                }else {
                    isRoot = false;
                    BPlusNode parent = new BPlusNode(false, true);
                    tree.root = parent;
                    tree.height = tree.height + 1;
                    left.parent = parent;
                    right.parent = parent;
                    parent.children.add(left);
                    parent.children.add(right);
                    parent.entries.add(right.entries.get(rightSize - 1));
                    entries = null;
                    children = null;
                }
            }
        }

        /**
         * 复制原节点到左右节点
         * @param key
         * @param value
         * @param left
         * @param right
         * @param tree
         */
        private void copy2Nodes(String key, String value, BPlusNode left, BPlusNode right, BPlusTree tree) {
            // 记录左节点要复制的位置
            int leftSize = tree.order / 2;
            boolean b = false;
            for (int i = 0; i < entries.size(); i++) {
                if(leftSize != 0) {
                    leftSize--;
                    if(!b && entries.get(i).key.compareTo(key) > 0) {
                        // 没有被插入，并且当前的key比传入的key大
                        left.entries.add(new Entry(key, value));
                        b = true;
                        i--;
                    }else {
                        left.entries.add(entries.get(i));
                    }
                }else {
                    if(!b && entries.get(i).key.compareTo(key) > 0){
                        right.entries.add(new Entry(key, value));
                        b = true;
                        i--;
                    }else {
                        right.entries.add(entries.get(i));
                    }
                }
            }
            if(!b) {
                right.entries.add(new Entry(key, value));
            }
        }

        /**
         * 插入或更新键值对
         * @param key
         * @param value
         */
        private void insertOrUpdate(String key, String value) {
            int low = 0;
            int high = entries.size() - 1;
            int mid = 0;
            while (low <= high) {
                mid = (low + high) / 2;
                int com = entries.get(mid).key.compareTo(key);
                if(com == 0) {
                    entries.get(mid).value = value;
                    break;
                }else if(com < 0) {
                    low = mid + 1;
                }else {
                    high = mid - 1;
                }
            }
            if(low > high) {
                entries.add(low, new Entry(key, value));
            }
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("isRoot: ");
            sb.append(isRoot);
            sb.append(", ");
            sb.append("isLeaf: ");
            sb.append(isLeaf);
            sb.append(", ");
            sb.append("keys: ");
            for (Entry entry : entries) {
                sb.append(entry.key);
                sb.append(", ");
            }
            sb.append(", ");
            return sb.toString();
        }

        /**
         * @param key
         * @return
         */
        private int contains(String key) {
            int low = 0;
            int high = entries.size() - 1;
            int mid = 0;
            while (low <= high) {
                mid = (low + high) / 2;
                int com = entries.get(mid).key.compareTo(key);
                if(com == 0) {
                    return mid;
                }else if(com < 0) {
                    low = mid + 1;
                }else {
                    high = mid - 1;
                }
            }
            return -1;
        }

        /**
         * 输出B+树
         * @param index
         */
        public void printBPlusTree(int index) {
            if(isLeaf) {
                System.out.print("层级：" + index + "，叶子结点，keys为：");
                for (int i = 0; i < entries.size(); i++) {
                    System.out.print(entries.get(i) + " ");
                }
                System.out.println();
            }else {
                System.out.print("层级：" + index + "，非叶子结点，keys为：");
                for (int i = 0; i < entries.size(); i++) {
                    System.out.print(entries.get(i) + " ");
                }
                System.out.println();
                for (int i = 0; i < children.size(); i++) {
                    children.get(i).printBPlusTree(index + 1);
                }
            }
        }

    }

    private static class Entry {

        private String key;
        private String value;

        public Entry(String key, String value) {
            this.key = key;
            this.value = value;
        }

        @Override
        public String toString() {
            return key + ":" + value;
        }
    }

    public static void main(String[] args) {
        int order = 3;
        BPlusTree tree = new BPlusTree(order);
        tree.insertOrUpdate("C", "C");
        tree.insertOrUpdate("N", "N");
        tree.insertOrUpdate("G", "G");
        tree.insertOrUpdate("A", "A");
        tree.insertOrUpdate("H", "H");
        tree.printBPlusTree();
    }


}
