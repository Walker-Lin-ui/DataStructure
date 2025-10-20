package com.data.list;

public class LinkList2 {

    private int n;
    /**
     * 首节点
     */
    private Node head;

    public LinkList2() {
        n = 0;
        head = new Node(null, null);
    }

    /**
     * 判断是否为空
     * @return
     */
    public boolean isEmpty() {
        return n==0;
    }

    public int length() {
        return n;
    }

    /**
     * 置空链表
     */
    public void clear() {
        n = 0;
        head.item = null;
        head.next = null;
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
        Node p = head.next;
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
        // 先找到待插入位置前一个元素
        Node pre = head;
        for (int i = 0; i < index; i++) {
            pre = pre.next;
        }
        // 到这里，待插入位置的上一个结点就找到了
        // 先取出原本的“下一个节点”
        Node next = pre.next;
        // 先让新节点直接脸上next
        Node node = new Node(v, next);
        // 将上一个结点的next指针指向新节点
        pre.next = node;
        n++;
    }
    /**
     * 向链表中添加一个元素，添加到最后
     * @param v
     */
    public void insert(String v) {
        insert(n, v);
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
        Node pre = head;
        for (int i = 0; i < index; i++) {
            pre = pre.next;
        }
        // 到这里，待删除位置上一个结点就找到了
        // 取出待删除节点
        Node current = pre.next;
        // 找到待删除节点的下一个结点
        Node next = current.next;
        // 把current和next连接断开
        current.next = null;
        String item = current.item;
        current.item = null;
        // 把pre和next连起来
        pre.next = next;
        n--;
        return item;
    }

    /**
     * 返回v在链表中首次出现的索引位置
     * @param v
     * @return
     */
    public int indexOf(String v) {
        Node p = head.next;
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

    /**
     * 链表的反转
     */
    public void reverse() {
        if(n == 0) {
            return;
        }
        reverse(head.next);
    }

    /**
     * 反转指定节点
     * @param current
     * @return
     */
    public Node reverse(Node current) {
        if(current.next == null) {
            head.next = current;
            return current;
        }
        // 想反转当前节点，就要先把下一个节点反转了
        Node next = reverse(current.next);
        next.next = current;
        current.next = null;
        return current;
    }


    private static class Node {
        public String item;
        public Node next;

        public Node(String item, Node next) {
            this.item = item;
            this.next = next;
        }
    }

    public static void main(String[] args) {
        LinkList2 list = new LinkList2();
        list.insert("1");
        list.insert("2");
        list.insert("3");
        list.insert("4");
        System.out.println(list.get(0) + list.get(1) + list.get(2) + list.get(3));
        list.reverse();
        System.out.println(list.get(0) + list.get(1) + list.get(2) + list.get(3));
    }
}
