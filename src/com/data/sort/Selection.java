package com.data.sort;

import java.util.Arrays;

public class Selection {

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
        // 每一轮遍历，轮数为i
        for (int i = 0; i <= arr.length - 2; i++) {
            // 每一轮遍历，都是找这一轮剩余数据的最小值，放到i处
            // 先假设第i处的是最小值所在的索引位置
            int minIndex = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (greater(arr[minIndex], arr[j])) {
                    // 如果遍历到的值，比假设的最小值还要小，就假设遍历到的位置是最小值所在的位置
                    minIndex = j;
                }
            }
            // 循环完毕，本轮最小值找到了，位置就是minIndex。将其放到第i处
            exch(arr, i, minIndex);
        }
    }

    public static void main(String[] args) {
        int[] arr = {4,6,8,7,9,2,1};
        sort(arr);
        System.out.println(Arrays.toString(arr));
    }

}
