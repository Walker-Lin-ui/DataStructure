package com.data.list;

public class MidList {

    private static class Node {
        public int item;
        public Node next;

        public Node(int item, Node next) {
            this.item = item;
            this.next = next;
        }
    }

    /**
     * 获取链表中间值
     * @param first
     * @return
     */
    private static int getMid(Node first) {
        // 快指针
        Node fast = first;
        // 慢指针
        Node slow = first;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow.item;
    }

    public static void main(String[] args) {
        Node first = new Node(1, null);
        Node p = first;
        for (int i = 2; i <= 7; i++) {
            Node node = new Node(i, null);
            p.next = node;
            p = node;
        }
        System.out.println(getMid(first));
    }
}
