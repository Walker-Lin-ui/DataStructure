package com.data.algorithm;

public class Demo4 {
    public static void main(String[] args) {
        long time = System.nanoTime();
        int result = fun(1000);
        long end = System.nanoTime();
        System.out.println(result);
        System.out.println(end - time);
    }

    private static int fun(int i) {
        int result = 1;
        for (int j = 1; j <= i; j++) {
            result *= j;
        }
        return result;
    }

}
