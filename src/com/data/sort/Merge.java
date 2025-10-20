package com.data.sort;

import java.lang.reflect.Array;
import java.util.Arrays;

public class Merge {

    /**
     * 完成归并操作的辅助数组
     */
    private static int[] assist;

    /**
     * 对arr进行排序操作
     * @param arr
     */
    public static void sort(int[] arr) {
        assist = new int[arr.length];
        int lo = 0;
        int hi = arr.length - 1;
        sort(arr, lo, hi);
    }

    /**
     * 对数组进行排序
     * 排序范围是lo到hi
     * @param a
     * @param lo
     * @param hi
     */
    private static void sort(int[] a, int lo, int hi) {
        // 递归结束条件，lo >= hi，此时说明拆成只有一个元素的数组
        if(lo >= hi) {
            return;
        }
        // 计算中间的索引
        int mid = (lo + hi) / 2;
        // lo到mid进行排序
        sort(a, lo, mid);
        // 从mid+1到hi进行排序
        sort(a, mid+1, hi);
        // 执行完上面两次排序，数组就已经有序了，然后进行合并
        merge(a, lo, mid, hi);
    }

    /**
     * 从索引lo到所以mid为一个子组，从索引mid+1到索引hi为另一个子组，
     * 把数组a中的这两个子组的数据合并成一个有序的大组（从索引lo到索引hi）
     * @param a
     * @param lo
     * @param mid
     * @param hi
     */
    private static void merge(int[] a, int lo, int mid, int hi) {
        // 定义箭头i，记录辅助数组填充到了哪个位置
        int i = lo;
        // 定义两个箭头p1和p2，分别代表当前拷贝到了数组左边/右边第几个元素
        int p1 = lo;
        int p2 = mid + 1;
        // 如果p1没超过mid，且，p2没超过hi，才继续拷贝
        while (p1 <= mid && p2 <= hi) {
            // 每次循环，都是比较数组左边p1位置的元素和数组右边p2位置的元素哪个小
            // 谁小，就将谁放到临时数组的i处，之后，将i+1，并将刚才的箭头也+1
            if(less(a[p1], a[p2])) {
                assist[i] = a[p1];
                i++;
                p1++;
            }else {
                assist[i] = a[p2];
                i++;
                p2++;
            }
        }
        // 第一次循环不一定完全处理完
        // 情况1：如果p2<=hi，右边数组还没有处理完，继续处理右边数组
        while (p2 <= hi) {
            assist[i] = a[p2];
            i++;
            p2++;
        }
        // 情况2：如果p1<=mid，说明左边数组还没处理完，继续处理左边数组
        while (p1 <= mid) {
            assist[i] = a[p1];
            i++;
            p1++;
        }
        // 到这里，assist数组中的数据，从lo到hi是有序的
        // 将辅助数组中有序部分的数据拷贝到原数组中去
        for (int j = lo; j <= hi; j++) {
            a[j] = assist[j];
        }
    }

    /**
     * 判断v是否小于w
     *
     * @param v
     * @param w
     * @return
     */
    private static boolean less(int v, int w) {
        return v < w;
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

    public static void main(String[] args) {
        int[] a = {8,4,5,7,1,3,6,2};
        sort(a);
        System.out.println(Arrays.toString(a));
    }
}
