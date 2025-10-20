package com.data.sort;

import java.lang.reflect.Array;
import java.util.Arrays;

public class Shell {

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
        // 计算h
        int n = arr.length;
        int h = 1;
        while (h < n / 2) {
            h = 2 * h + 1;
        }
        // 只要增量不为0，就继续排
        while (h >= 1) {
            // 外层循环，每次循环到的位置，从这里开始，与前面同组的数据进行插入排序
            for (int i = h; i < n; i++) {
                // 内层循环，j每次都是从要插排的元素开始
                // 每次插排跟 逻辑上 相邻的元素相比，比较时，每个元素跨度都是h
                for (int j = i; j >= h; j=j-h) {
                    if(greater(arr[j-h], arr[j])) {
                        exch(arr, j, j-h);
                    }else {
                        break;
                    }
                }
            }
            // 每次排序完，给h减半
            h = h / 2;
        }
    }

    public static void main(String[] args) {
        int[] arr = {9,1,2,5,7,4,8,6,3,5};
        sort(arr);
        System.out.println(Arrays.toString(arr));
    }

}
