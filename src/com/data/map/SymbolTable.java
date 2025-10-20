package com.data.map;

public class SymbolTable {

    private Node head;
    private int n;

    public SymbolTable() {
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
    public String get(String key) {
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
    public String put(String key, String value) {
        // 从符号表中查找key是否存在
        Node node = head;
        while (node.next != null) {
            node = node.next;
            if(node.key.equals(key)) {
                // 只要进来，说明key在符号表中已经存在
                // 替换新值返回旧值
                String oldValue = node.value;
                node.value = value;
                return oldValue;
            }
        }
        // 头插法
        Node first = head.next;
        Node newNode = new Node(key, value, first);
        head.next = newNode;
        n++;
        return null;
    }

    /**
     * 根据key，删除符号表中的键值对，并返回被删除的value
     * @param key
     * @return
     */
    public String delete(String key) {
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
        private String key;
        private String value;
        private Node next;

        public Node(String key, String value, Node next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    public static void main(String[] args) {
        SymbolTable table = new SymbolTable();
        table.put("2", "古力娜扎");
        table.put("1", "迪丽热巴");
        table.put("3", "马尔扎哈");
        table.put("2", "真皮沙发");
        System.out.println(table.get("1"));
        System.out.println(table.get("2"));
        System.out.println(table.get("3"));
    }

}
