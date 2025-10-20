package com.data.algorithm;

public class Demo3 {
    public static void main(String[] args) {
        long time = System.nanoTime();
        int result = fun(1000);
        long end = System.nanoTime();
        System.out.println(result);
        System.out.println(end - time);
    }

    private static int fun(int i) {
        if(i == 1) {
            return 1;
        }
        return i * fun(i - 1);
    }

}
