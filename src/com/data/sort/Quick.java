package com.data.sort;

import java.util.Arrays;

public class Quick {

    /**
     * 对数组a进行排序
     * @param a
     */
    public static void sort(int[] a) {
        int lo = 0;
        int hi = a.length - 1;
        sort(a, lo ,hi);
    }

    /**
     * 对数组a中从索引lo到索引hi之间的元素进行排序
     * @param a
     * @param lo
     * @param hi
     */
    private static void sort(int[] a, int lo, int hi) {
        if(lo >= hi) {
            return;
        }
        // 找基准值所在的索引
        int p = partition(a, lo, hi);
        // 分别对基准值左边和右边的元素进行排序
        sort(a, lo, p-1);
        sort(a, p+1, hi);
    }

    /**
     * 对数组a中，从索引lo到索引hi之间的元素进行分组，并返回分组界限对应的索引
     * @param a
     * @param lo
     * @param hi
     * @return
     */
    public static int partition(int[] a, int lo, int hi) {
        // 以最左边的值视为基准值
        int key = a[lo];
        // 定义左箭头，初始值指向最左边的元素
        int left = lo;
        // 定义右箭头，初始值指向右侧下一个位置
        int right = hi + 1;
        // 进行切分
        while (true) {
            // 从右往左扫描，找到一个比基准值小的元素
            while (less(key, a[--right])) {
                // 每次遍历到的值大于等于key，就会进入循环中
                // 理论上来说，循环体内不需要任何代码，只要找到了小于等于key的值，循环会自动结束
                // 但是如果最左边的元素本身就是最小元素，那么将永远找不到，最终right会移动到最左边
                // 因此要判断，如果right已经扫描到最左边了，就不需要扫描了
                if(right == lo) {
                    break;
                }
            }
            // 再次从左往右扫描，找到一个比基准值大的数据
            while (less(a[++left], key)) {
                // 每次遍历到的值只要小于key，就会进入到循环中
                // 理论上来说，循环体内不需要任何代码，只要找到了大于key的值，循环会自动结束
                // 但是如果最左边的元素本身就是最大元素，那么将永远找不到，最终left会移动到最右边
                // 因此要判断，如果left已经扫描到最右边了，不需要扫描了
                if(left == hi) {
                    break;
                }
            }
            // 两次循环完毕，如果left小于right，说明分别找到了比基准值大和小的数据
            // 交换这两个值即可
            if(left < right) {
                exch(a, left, right);
            }else {
                // 否则，left >= right，说明left和right重叠了，找完了
                // 交换当前位置和最左边的元素
                exch(a, lo, right);
                // 终止循环
                return right;
            }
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
        int[] a = {6, 1, 2, 7, 9, 3, 4, 5, 8} ;
        sort(a);
        System.out.println(Arrays.toString(a));
    }
}
