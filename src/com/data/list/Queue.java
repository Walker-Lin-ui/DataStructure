package com.data.list;

public class Queue {

    private int n;
    /**
     * 队列底部
     */
    private Node head;

    /**
     * 队列顶部
     */
    private Node last;

    public Queue() {
        n = 0;
        head = new Node(null, null);
        last = null;
    }

    /**
     * 判断是否为空
     * @return
     */
    public boolean isEmpty() {
        return n==0;
    }

    public int size() {
        return n;
    }


    /**
     * 入列
     * @param t
     */
    public void enqueue(String t) {
        if(last == null) {
            // 首次入列
            last = new Node(t, null);
            head.next = last;
        }else {
            Node old = last;
            Node node = new Node(t, null);
            old.next = node;
            last = node;
        }
        n++;
    }

    /**
     * 出列操作
     * @return
     */
    public String dequeue() {
        if(isEmpty()) {
            return null;
        }
        Node first = head.next;
        head.next = first.next;
        first.next = null;
        n--;
        // 删除完毕后，如果成了空队列，就把last置为null
        if(isEmpty()) {
            last = null;
        }
        return first.item;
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
        Queue queue = new Queue();
        queue.enqueue("迪丽热巴");
        queue.enqueue("古力娜扎");
        queue.enqueue("马尔扎哈");
        queue.enqueue("真皮沙发");
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
    }

}
