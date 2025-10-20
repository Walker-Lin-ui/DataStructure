package com.data.sort;

/**
 * 测试希尔排序和插入排序性能
 */
public class Test1 {
    public static void main(String[] args) {
        int n = 30000;
        int[] a1 = new int[n];
        int[] a2 = new int[n];
        for (int i = 0; i < n; i++) {
            // 随机生成1-10000的整数
            int num = (int)(Math.random() * n + 1);
            a1[i] = num;
            a2[i] = num;
        }
        long s1 = System.currentTimeMillis();
        Insertion.sort(a1);
        long e1 = System.currentTimeMillis();
        System.out.println(e1 - s1);

        long s2 = System.currentTimeMillis();
        Shell.sort(a2);
        long e2 = System.currentTimeMillis();
        System.out.println(e2 - s2);
    }
}
