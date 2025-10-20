package com.data.sort;

import java.util.Arrays;

public class Insertion {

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
     * 对数组arr进行排序
     *
     * @param arr
     */
    public static void sort(int[] arr) {
        // 外层循环，控制未排序数组，每次都从未排序部分取第一个元素
        for (int i = 1; i < arr.length; i++) {
            // 内层循环，比较当前位置与上一个位置的大小
            // 只要当前位置的元素比上一个位置要小，就交换
            // 只要出现一次条件不满足，说明位置找到了，直接终止本次比较
            for (int j = i; j > 0; j--) {
                if(greater(arr[j-1], arr[j])) {
                    exch(arr, j-1, j);
                }else {
                    break;
                }
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {4,3,2,10,12,1,5,6};
        sort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
