package com.data.tree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BTree {

    /**
     * 最小度
     */
    private static final int DEFAULT_T = 2;

    /**
     * 根节点
     */
    private Node root;

    private int t = DEFAULT_T;

    /**
     *非根节点最小键值对数
     */
    private int minKeySize = t - 1;

    /**
     * 非根节点最大键值对数
     */
    private int maxKeySize = 2*t-1;

    public BTree() {
        root = new Node();
        root.leaf = true;
    }

    public BTree(int t) {
        this();
        this.t = t;
        this.minKeySize = t - 1;
        this.maxKeySize = 2*t-1;
    }

    private int compare(String key1, String key2) {
        return key1.compareTo(key2);
    }

    /**
     * 搜索指定的key
     * @param key
     * @return
     */
    public String search(String key) {
        return search(root, key);
    }

    public String search(Node node, String key) {
        if(node == null) {
            return null;
        }
        SearchResult result = node.searchKey(key);
        if(result.exist) {
            return result.value;
        }else {
            return search(node.childAt(result.index), key);
        }
    }

    /**
     * 分裂一个满子节点
     * @param parentNode
     * @param childNode
     * @param index
     */
    private void splitNode(Node parentNode, Node childNode, int index) {
        if(childNode.size() < maxKeySize) {
            return;
        }
        // 创建一个node
        Node siblingNode = new Node();
        siblingNode.leaf = childNode.leaf;
        // 将满子节点中索引为t，2t-2的(t-1)个项插入到新节点中
        for (int i = 0; i <= minKeySize; i++) {
            siblingNode.addEntry(childNode.entryAt(t + i));
        }
        // 提取出满子节点的中间项，索引是t-1
        Entry midEntry = childNode.entryAt(t - 1);
        // 删除中间项右边的所有键值对
        for (int i = maxKeySize; i >= t-1 ; i--) {
            childNode.removeEntry(i);
        }
        // 如果满子节点不是叶子结点，还需要分它们的子节点
        if(!childNode.leaf) {
            // 将满子节点中索引为t, 2t-1 的 t个子节点插入到新的节点中
            for (int i = 0; i < minKeySize; i++) {
                siblingNode.addChild(childNode.childAt(t + i));
            }
            // 删除满子节点上面的子节点
            for (int i = maxKeySize; i >= t ; i--) {
                childNode.removeChild(i);
            }
        }

        // 把分裂的节点插入到父节点
        parentNode.insertEntry(midEntry, index);
        // 拼接新的子节点
        parentNode.insertChild(siblingNode, index + 1);

    }


    /**
     * 在一个非满节点中插入一个项
     * @param node
     * @param entry
     * @return
     */
    private boolean insertNotFull(Node node, Entry entry) {
        if(node.leaf) {
            return node.insertEntry(entry);
        }else {
            // 不是叶子结点
            // 找到entry在给定的节点应该插入的位置
            SearchResult result = node.searchKey(entry.key);
            if(result.exist) {
                return false;
            }
            // 获取到子节点
            Node childNode = node.childAt(result.index);
            boolean b = insertNotFull(childNode, entry);
            // 判断子节点是否是满节点
            if(childNode.size() == 2 * t) {
                splitNode(node, childNode, result.index);
                // 如果给定的entry的键大于分裂后新生成的键，则需要插入到该项的右边
                if(compare(entry.key, node.entryAt(result.index).key) > 0) {
                    childNode = node.childAt(result.index + 1);
                }
            }
            return b;
        }
    }

    public boolean insert(String key, String value) {
        boolean b = insertNotFull(root, new Entry(key, value));
        if(root.size() == maxKeySize + 1) {
            // 根节点满了，则树长高
            Node newRoot = new Node();
            newRoot.leaf = false;
            newRoot.addChild(root);
            splitNode(newRoot, root, 0);
            root = newRoot;
        }
        return b;
    }

    /**
     * 存在就更新，否则就插入
     * @param node
     * @param entry
     * @return
     */
    private String putNotFull(Node node, Entry entry) {
        if(node.leaf) {
            return node.putEntry(entry);
        }else {
            // 先找entry在给定节点应该插入的位置
            SearchResult result = node.searchKey(entry.key);
            if(result.exist) {
                return node.putEntry(entry);
            }
            // 获取到子节点
            Node childNode = node.childAt(result.index);
            if(childNode.size() == 2 * t - 1) {
                splitNode(node, childNode, result.index);
                // 如果给定的entry的键大于分裂后新生成的键，则需要插入到该项的右边
                if(compare(entry.key, node.entryAt(result.index).key) > 0) {
                    childNode = node.childAt(result.index + 1);
                }
            }
            return putNotFull(childNode, entry);
        }
    }

    public String put(String key, String value) {
        if(root.size() == maxKeySize) {
            // 根节点满了，则树长高
            Node newRoot = new Node();
            newRoot.leaf = false;
            newRoot.addChild(root);
            splitNode(newRoot, root, 0);
            root = newRoot;
        }
        return putNotFull(root, new Entry(key, value));
    }

    public void output() {
        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            Node node = queue.poll();
            for (int i = 0; i < node.size(); i++) {
                System.out.print(node.entryAt(i) +  " ");
            }
            System.out.println();
            if(!node.leaf) {
                for (int i = 0; i <= node.size(); i++) {
                    queue.offer(node.childAt(i));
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

    /**
     * 搜索结果类
     * 在B树节点中搜索指定的键值对返回的结果
     * 该结果有两部分组成，第一部分标识是否查找成功
     * 如果查找成功，第二部分标识给定键值对在B树节点中的位置
     * 如果查找失败，第二部分标识给定键值对应该插入的位置
     */
    private static class SearchResult {
        private boolean exist;
        private int index;
        private String value;

        public SearchResult(boolean exist, int index) {
            this.exist = exist;
            this.index = index;
        }

        public SearchResult(boolean exist, int index, String value) {
            this.exist = exist;
            this.index = index;
            this.value = value;
        }
    }

    private static class Node {
        /**
         * 结点的项，按键非降序存放
         */
        private List<Entry> entries;

        /**
         * 子节点
         */
        private List<Node> children;

        private boolean leaf;

        public Node() {
            entries = new ArrayList<>();
            children = new ArrayList<>();
            leaf = false;
        }

        public int size() {
            return entries.size();
        }

        /**
         * 比较两个key的大小。
         * 如果大于0，则key1 > key2
         * 如果小于0，则key1 < key2
         * 否则，则相等
         * @param key1
         * @param key2
         * @return
         */
        private int compare(String key1, String key2) {
            return key1.compareTo(key2);
        }

        /**
         * 在节点中查找给定的键
         * @param key
         * @return
         */
        public SearchResult searchKey(String key) {
            int low = 0;
            int high = entries.size() - 1;
            int mid = 0;
            while (low <= high) {
                // 计算中间值索引
                mid = (low + high) / 2;
                // 根据索引取值
                Entry entry = entries.get(mid);
                if(compare(entry.key, key) == 0) {
                    // 相同，说明找到了，什么都不做
                    break;
                }else if(compare(entry.key, key) > 0) {
                    high = mid - 1;
                }else {
                    low = mid + 1;
                }
            }
            // 循环完毕，说明节点的键值对遍历完毕
            boolean result = false;
            int index = 0;
            String value = null;
            if(low <= high) {
                result = true;
                index = mid;
                value = entries.get(index).value;
            }else {
                result = false;
                index = low;
            }
            return new SearchResult(result, index, value);
        }

        /**
         * 把给定的项加入到当前节点的末尾
         * @param entry
         */
        public void addEntry(Entry entry) {
            entries.add(entry);
        }

        /**
         * 根据索引删除entry
         * @param index
         * @return
         */
        public Entry removeEntry(int index) {
            return entries.remove(index);
        }

        /**
         * 通过索引获取entry
         * @param index
         * @return
         */
        public Entry entryAt(int index) {
            return entries.get(index);
        }

        /**
         * 如果值存在。则替换
         * 如果不存在，则添加
         * @param entry
         * @return
         */
        public String putEntry(Entry entry) {
            SearchResult result = searchKey(entry.key);
            if(result.exist) {
                String oldValue = entries.get(result.index).value;
                entries.get(result.index).value = entry.value;
                return oldValue;
            }else {
                insertEntry(entry, result.index);
                return null;
            }
        }

        /**
         * 插入指定的项
         * 插入成功后，返回true，否则false
         * @param entry
         */
        public boolean insertEntry(Entry entry) {
            SearchResult result = searchKey(entry.key);
            if(result.exist) {
                return false;
            }else {
                insertEntry(entry, result.index);
                return true;
            }
        }

        /**
         * 在指定的索引位置插入给定的值
         * @param entry
         * @param index
         */
        private void insertEntry(Entry entry, int index) {
            List<Entry> newEntries = new ArrayList<>();
            int i = 0;
            for (; i < index; i++) {
                newEntries.add(entries.get(i));
            }
            newEntries.add(entry);
            for (; i < entries.size(); i++) {
                newEntries.add(entries.get(i));
            }
            entries.clear();
            entries = newEntries;
        }

        public Node childAt(int index) {
            if(leaf) {
                return null;
            }
            return children.get(index);
        }

        public void addChild(Node child) {
            children.add(child);
        }

        public void removeChild(int index) {
            children.remove(index);
        }

        public void insertChild(Node child, int index) {
            List<Node> newChild = new ArrayList<>();
            int i = 0;
            for (; i < index; i++) {
                newChild.add(children.get(i));
            }
            newChild.add(child);
            for (; i < children.size(); i++) {
                newChild.add(children.get(i));
            }
            children.clear();
            children = newChild;
        }

    }

    public static void main(String[] args) {
        BTree tree = new BTree(3);
        tree.insert("C", "C");
        tree.insert("N", "N");
        tree.insert("G", "G");
        tree.insert("A", "A");
        tree.insert("H", "H");
        tree.insert("E", "E");
        tree.insert("K", "K");
        tree.insert("Q", "Q");
        tree.insert("M", "M");
        tree.insert("F", "F");
        tree.insert("W", "W");
        tree.insert("L", "L");
        tree.insert("T", "T");
    }


}
