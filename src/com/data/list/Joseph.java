package com.data.list;

public class Joseph {

    private static class Node {
        public int item;
        public Node next;

        public Node(int item, Node next) {
            this.item = item;
            this.next = next;
        }
    }

    public static void main(String[] args) {
        Node first = new Node(1, null);
        Node p = first;
        for (int i = 2; i <= 41; i++) {
            Node node = new Node(i, null);
            p.next = node;
            p = node;
            if(i == 41) {
                p.next = first;
            }
        }
        int count = 0;
        Node n = first;
        // 记录上一个节点
        Node back = null;
        while (n != n.next.next) {
            // 报数
            count++;
            if(count == 3) {
                // current仅仅是最后用于断开死亡人的连线用的
                Node current = n;
                // 走一个
                back.next = n.next;
                System.out.println("当前死亡的人:" +n.item);
                count = 0;
                n = n.next;
                current.next = null;
            }else {
                // 记录上一个结点
                back = n;
                // 下一个人继续报数
                n = n.next;
            }
        }
        System.out.println("结束了");
    }
}
