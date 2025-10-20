package com.data.list;

public class TowWayLinkList {

    private int n;
    private Node first;
    /**
     * 尾结点
     */
    private Node last;

    public TowWayLinkList() {
        n = 0;
        first = new Node(null, null, null);
        last = null;
    }

    /**
     * 判断是否为空
     * @return
     */
    public boolean isEmpty() {
        return n == 0;
    }

    public int length() {
        return n;
    }

    /**
     * 置空链表
     */
    public void clear() {
        n = 0;
        first.next = null;
        first.item = null;
        first.pre = null;
        last = null;
    }

    /**
     * 读取并返回链表弟index位置处的元素
     * 如果index超出位置，应给出提示，返回-1
     * @param index
     * @return
     */
    public String get(int index) {
        if(index < 0 || index >= n) {
            System.out.println("当前元素不存在");
            return null;
        }
        // 取出第0个位置的元素
        Node p = first.next;
        for (int i = 0; i < index; i++) {
            p = p.next;
        }
        return p.item;
    }

    /**
     * 将元素v插入到链表index位置之前
     * @param index
     * @param v
     */
    public void insert(int index, String v) {
        if(index < 0 || index > n) {
            System.out.println("索引位置非法");
            return;
        }
        Node p = first;
        for (int i = 0; i < index; i++) {
            p = p.next;
        }
        Node next = p.next;
        Node node = new Node(p, v, next);
        p.next = node;
        next.pre = node;
        n++;
        if(index == n) {
            // 这种情况下，是往最后添加元素
            last = node;
        }
    }
    /**
     * 向链表中添加一个元素，添加到最后
     * @param v
     */
    public void insert(String v) {
        if(last == null) {
            Node node = new Node(first, v, null);
            first.next = node;
            last = node;
        }else {
            Node oldLast = last;
            Node node = new Node(oldLast, v, null);
            oldLast.next = node;
            last = node;
        }
        n++;
    }

    /**
     * 删除并返回链表中第index处的元素
     * @param index
     * @return
     */
    public String remove(int index) {
        if(index < 0 || index >= n) {
            System.out.println("当前元素不存在");
            return null;
        }
        Node p = first;
        for (int i = 0; i < index; i++) {
            p = p.next;
        }
        Node current = p.next;
        Node next = current.next;
        p.next = next;
        current.pre = null;
        current.next = null;
        if(next != null) {
            next.pre = p;
        }else {
            last = p;
        }
        n--;
        return current.item;
    }

    /**
     * 返回v在链表中首次出现的索引位置
     * @param v
     * @return
     */
    public int indexOf(String v) {
        Node p = first.next;
        if(p == null) {
            return -1;
        }
        for (int i = 0; i < n; i++) {
            // 取出当前位置的值与v比较，如果一致，就返回索引，不一致，就将箭头右移
            if(p.item.equals(v)) {
                return i;
            }else {
                p = p.next;
            }
        }
        return -1;
    }
    public String getFirst() {
        if(isEmpty()) {
            return null;
        }
        return first.next.item;
    }
    public String getLast() {
        if(isEmpty()) {
            return null;
        }
        return last.item;
    }

    private static class Node {
        private Node pre;
        private String item;
        private Node next;

        public Node(Node pre, String item, Node next) {
            this.pre = pre;
            this.item = item;
            this.next = next;
        }
    }

    public static void main(String[] args) {
        TowWayLinkList list = new TowWayLinkList();
        list.insert("1");
        list.insert("2");
        list.insert("3");
        list.insert("4");
        list.insert("5");
        list.insert("6");
        list.insert("7");
        list.insert("8");
        list.insert("9");
        list.insert("10");
        list.insert("11");
        list.insert("12");
        list.remove(11);
        list.remove(2);
        list.remove(1);
        list.remove(3);
        list.remove(4);
        list.remove(10);
    }
}
