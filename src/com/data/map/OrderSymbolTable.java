package com.data.map;

public class OrderSymbolTable {

    private Node head;
    private int n;

    public OrderSymbolTable() {
        n = 0;
        head = new Node(null, null, null);
    }

    /**
     * 根据key找值
     * 虽然图解上符号表和链表已经完全不一样了
     * 但是实现上依然是链表的方式实现
     * 只不过数据部分现在是两个，一个key一个value
     * 之前查找链表是通过索引去查找
     * 而符号表则没有索引的概念，而是通过key去查找
     * @param key
     * @return
     */
    public String get(Integer key) {
        // 遍历符号表，对比每一个key，只要当前遍历到key与查找的key一致，就说明找到了
        Node node = head;
        while (node.next != null) {
            node = node.next;
            if(node.key.equals(key)) {
                return node.value;
            }
        }
        return null;
    }

    /**
     * 向符号表中以键值对的形式存储数据
     * 如果key在符号表中已经有对应的value
     * 就替换新的值，返回旧的值
     * @param key
     * @param value
     * @return
     */
    public String put(Integer key, String value) {
        Node currentNode = head.next;
        // 上一个结点
        Node pre = head;
        while (currentNode != null && key > currentNode.key) {
            pre = currentNode;
            currentNode = currentNode.next;
        }
        if(currentNode != null && key.equals(currentNode.key)) {
            // 位置找到了，但是key已存在，新值换旧值
            String temp = currentNode.value;
            currentNode.value = value;
            return temp;
        }
        // 整个循环走完，确定了待插入位置
        Node node = new Node(key, value, currentNode);
        pre.next = node;
        n++;
        return null;
    }

    /**
     * 根据key，删除符号表中的键值对，并返回被删除的value
     * @param key
     * @return
     */
    public String delete(Integer key) {
        // 遍历符号表
        Node node = head;
        while (node.next != null) {
            if(node.next.key.equals(key)) {
                // 待删除元素找到了
                Node next = node.next;
                node.next = next.next;
                next.next = null;
                n--;
                return next.value;
            }
            node = node.next;
        }
        return null;
    }

    public int size() {
        return n;
    }

    private static class Node {
        private Integer key;
        private String value;
        private Node next;

        public Node(Integer key, String value, Node next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    public static void main(String[] args) {
        OrderSymbolTable table = new OrderSymbolTable();
        table.put(2, "古力娜扎");
        table.put(1, "迪丽热巴");
        table.put(3, "马尔扎哈");
        table.put(2, "真皮沙发");
        System.out.println(table.get(1));
        System.out.println(table.get(2));
        System.out.println(table.get(3));
    }

}
