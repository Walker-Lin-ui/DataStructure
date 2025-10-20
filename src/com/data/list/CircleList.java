package com.data.list;

public class CircleList {

    private static class Node {
        public String item;
        public Node next;

        public Node(String item, Node next) {
            this.item = item;
            this.next = next;
        }
    }

    /**
     * 判断链表是否有环
     * @param first
     * @return
     */
    public static boolean isCircle(Node first) {
        Node fast = first;
        Node slow = first;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if(fast == slow) {
                return true;
            }
        }
        return false;
    }

    /**
     * 找链表中环的起点
     * @param first
     * @return
     */
    public static String getCircleEnter(Node first) {
        Node fast = first;
        Node slow = first;
        // 临时指针，当快慢指针相遇之后开始跑，以慢指针的速度跑
        Node temp = first;
        boolean flag = false;
        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
            if(fast == slow) {
                // 快慢指针相遇了，说明有环
                flag = true;
                break;
            }
        }
        if(flag) {
            // flag为true，说明链表形成环
            while (true) {
                slow = slow.next;
                temp = temp.next;
                if(temp == slow) {
                    // 临时指针和慢指针相遇，该位置就是环的起点
                    return temp.item;
                }
            }
        }
        return null;
    }


    public static void main(String[] args) {
        Node n1 = new Node("1", null);
        Node n2 = new Node("2", null);
        Node n3 = new Node("3", null);
        Node n4 = new Node("4", null);
        Node n5 = new Node("5", null);
        Node n6 = new Node("6", null);
        Node n7 = new Node("7", null);
        Node n8 = new Node("8", null);
        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n5;
        n5.next = n6;
        n6.next = n7;
        n7.next = n8;
        n8.next = n3;
        System.out.println(getCircleEnter(n1));
    }
}
