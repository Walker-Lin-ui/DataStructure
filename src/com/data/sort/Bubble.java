package com.data.sort;

import java.util.Arrays;

public class Bubble {

    /**
     * 判断v是否大于w
     *
     * @param v
     * @param w
     * @return
     */
    private static boolean greater(int v, int w) {
        return v > w;
    }

    /**
     * 交换数组a索引i和j位置的值
     *
     * @param a
     * @param i
     * @param j
     */
    private static void exch(int[] a, int i, int j) {
        int tmp = a[i];
        a[i] = a[j];
        a[j] = tmp;
    }

    /**
     * 对数组a进行排序
     *
     * @param a
     */
    public static void sort(int[] a) {
        // 外层循环，从数组长度-1到1
        for (int i = a.length - 1; i > 0; i--) {
            // 内层循环是每次比较，都比不到i
            for (int j = 0; j < i; j++) {
                if(greater(a[j], a[j + 1])) {
                    exch(a, j, j + 1);
                }
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {4,5,6,3,2,1};
        sort(arr);
        System.out.println(Arrays.toString(arr));
    }

}
