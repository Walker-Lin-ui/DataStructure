package com.data.list;

public class StackTest {
    public static void main(String[] args) {
        String str = "(把嘎洒)(风格啊)(阿达的)(啊打撒(阿斯顿撒 (但是   ))你看卡 ）)";
        boolean isMatch = match(str);
        System.out.println(isMatch);
    }

    private static boolean match(String str) {
        // 1. 创建一个栈来存储左括号
        Stack stack = new Stack();
        // 2. 从左到右遍历字符串，拿到每一个字符
        for (int i = 0; i < str.length(); i++) {
            // 拿到每一个字符
            String currentChar = str.charAt(i) + "";
            // 3. 判断该字符串是不是左括号，如果是，就放入栈中
            if(currentChar.equals("(")) {
                stack.push(currentChar);
            }else if(currentChar.equals(")")) {
                // 4.判断该字符串是否是右括号，如果是，从栈中弹出一个元素t
                String t = stack.pop();
                // 判断t是否为null。如果为null说明没有左括号匹配，就说明不匹配
                if(t == null) {
                    return false;
                }
                // 如果不是null，说明匹配到了，继续下一个字符匹配
            }
        }
        // 循环完毕后，判断栈是否还有剩余的左括号。如果有，说明不匹配，如果没有，则匹配
        if(stack.isEmpty()) {
            return true;
        }
        return false;
    }
}
