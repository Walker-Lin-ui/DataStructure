package com.data.tree;

import java.util.Arrays;

public class Heap {

    /**
     * 存储堆的数组
     */
    private Integer[] items;
    private int n;

    /**
     * 创建堆，初始化容量
     *
     * @param capacity
     */
    public Heap(int capacity) {
        items = new Integer[capacity + 1];
        n = 0;
    }

    public boolean less(int i, int j) {
        return items[i] < items[j];
    }

    public int size() {
        return n;
    }

    public void exch(int i, int j) {
        int tmp = items[i];
        items[i] = items[j];
        items[j] = tmp;
    }

    /**
     * 向堆中插入值
     *
     * @param value
     */
    public void insert(Integer value) {
        // 直接存
        n++;
        items[n] = value;
        swim(n);
    }

    /**
     * 删除堆中最大元素，并返回这个最大元素
     *
     * @return
     */
    public Integer delMax() {
        Integer max = items[1];
        // 交换第1处和最后一处的值
        exch(1, n);
        // 删除最后一个位置的值
        items[n] = null;
        n--;
        // 下沉
        sink(1);
        return max;
    }

    /**
     * 使用上浮算法使索引k处的元素能在堆中处于一个正确的位置
     *
     * @param k
     */
    private void swim(int k) {
        // 判断k是否大于1，只要大于1，就继续上浮
        while (k > 1) {
            // 比较当前节点和父节点，如果父节点比当前节点小，那么就交换
            if (less(k / 2, k)) {
                exch(k / 2, k);
            }
            k = k / 2;
        }
    }

    /**
     * 使用下沉算法使索引k处的元素能在堆中处于一个正确的位置
     *
     * @param k
     */
    private void sink(int k) {
        // 判断当前位置不是叶子结点（没有子节点）
        while (k * 2 <= n) {
            // 找子节点中较大的一方
            int maxIndex;
            if (k * 2 + 1 <= n) {
                // 存在右节点
                if (less(k * 2, k * 2 + 1)) {
                    maxIndex = k * 2 + 1;
                } else {
                    maxIndex = k * 2;
                }
            } else {
                // 不存在右节点
                maxIndex = k * 2;
            }
            // 比较较大的子节点跟当前节点谁更大，如果当前节点不小，就结束循环
            if (!less(k, maxIndex)) {
                break;
            }
            // 当前节点的元素更小，交换位置
            exch(k, maxIndex);
            k = maxIndex;
        }
    }


    /**
     * 使用下沉算法使索引k处的元素能在堆中处于一个正确的位置
     *
     * @param k
     */
    private void sink(int k, int index) {
        // 判断当前位置不是叶子结点（没有子节点）
        while (k * 2 <= index) {
            // 找子节点中较大的一方
            int maxIndex;
            if (k * 2 + 1 <= index) {
                // 存在右节点
                if (less(k * 2, k * 2 + 1)) {
                    maxIndex = k * 2 + 1;
                } else {
                    maxIndex = k * 2;
                }
            } else {
                // 不存在右节点
                maxIndex = k * 2;
            }
            // 比较较大的子节点跟当前节点谁更大，如果当前节点不小，就结束循环
            if (!less(k, maxIndex)) {
                break;
            }
            // 当前节点的元素更小，交换位置
            exch(k, maxIndex);
            k = maxIndex;
        }
    }

    public int get(int index) {
        return items[index + 1];
    }

    public void set(int index, int value) {
        items[index + 1] = value;
        n++;
    }

    private static void sort(Integer[] arr) {
        Heap heap = new Heap(arr.length);
        createHeap(heap, arr);
        int index = heap.size();
        while (index != 1) {
            heap.exch(1, index);
            index--;
            heap.sink(1, index);
        }
        for (int i = 0; i < arr.length; i++) {
            arr[i] = heap.get(i);
        }
    }

    private static void createHeap(Heap heap, Integer[] arr) {
        for (int i = 0; i < arr.length; i++) {
            heap.set(i, arr[i]);
        }
        for (int i = arr.length / 2; i > 0; i--) {
            heap.sink(i, arr.length);
        }
    }

    public static void main(String[] args) {
        Integer[] arr = {3, 6, 1, 2, 9, 7, 8, 4, 5, 10, 11};
        sort(arr);
        System.out.println(Arrays.toString(arr));
    }

//
//    public static void main(String[] args) {
//        Heap heap = new Heap(11);
//        heap.insert(5);
//        heap.insert(1);
//        heap.insert(2);
//        heap.insert(8);
//        heap.insert(7);
//        heap.insert(9);
//        heap.insert(11);
//        heap.insert(4);
//        heap.insert(6);
//        heap.insert(10);
//        heap.insert(3);
//        while (heap.size() > 0) {
//            int delValue = heap.delMax();
//            System.out.println(delValue);
//        }
//
//    }

}
