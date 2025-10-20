package com.data.list;

public class Stack {

    private int n;
    /**
     * 栈顶
     */
    private Node top;

    public Stack() {
        n = 0;
        top = new Node(null, null);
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
     * 压栈
     * @param t
     * @return
     */
    public void push(String t) {
        // 拿到当前栈顶的元素
        Node next = top.next;
        // 创建新的结点，链接到栈顶元素
        Node node = new Node(t, next);
        // top重新指向新的栈顶元素
        top.next = node;
        n++;
    }

    /**
     * 弹栈
     * @return
     */
    public String pop() {
        // 拿到栈顶的元素
        Node item = top.next;
        if(item == null) {
            return null;
        }
        top.next = item.next;
        n--;
        item.next = null;
        return item.item;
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
        Stack stack = new Stack();
        stack.push("迪丽热巴");
        stack.push("古力娜扎");
        stack.push("马尔扎哈");
        stack.push("真皮沙发");
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
    }
}
