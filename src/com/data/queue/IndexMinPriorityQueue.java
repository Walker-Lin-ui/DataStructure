package com.data.queue;

public class IndexMinPriorityQueue {

    /**
     * 存储数据的数组
     */
    private double[] items;

    /**
     * 保存每个元素在items数组中的索引，pq数组需要堆有序
     */
    private int[] pq;

    /**
     * 保存pq的逆序，pq的值作为索引，pq的索引作为值
     */
    private int[] qp;

    private int n;

    public IndexMinPriorityQueue(int capacity) {
        items = new double[capacity + 1];
        pq = new int[capacity + 1];
        qp = new int[capacity + 1];
        n = 0;
        for (int i = 0; i < qp.length; i++) {
            qp[i] = -1;
        }
    }

    public int size() {
        return n;
    }

    private boolean less(int i, int j) {
        return items[pq[i]] < items[pq[j]];
    }

    public boolean isEmpty() {
        return n== 0;
    }

    public void exch(int i, int j) {
        int temp = pq[i];
        pq[i] = pq[j];
        pq[j] = temp;
        qp[pq[i]] = i;
        qp[pq[j]] = j;
    }

    public boolean contains(int k) {
        return qp[k] != -1;
    }

    public int minIndex() {
        return pq[1];
    }

    public void swim(int k) {
        while (k > 1) {
            if(less(k, k / 2)) {
                exch(k, k / 2);
            }
            k = k / 2;
        }
    }

    public void sink(int k) {
        while (k * 2 <= n) {
            int minIndex;
            if(k * 2 + 1 <= n) {
                if(less(k * 2, k * 2 + 1)) {
                    minIndex = k * 2;
                }else {
                    minIndex = k * 2 + 1;
                }
            }else {
                minIndex = k * 2;
            }
            if(less(minIndex, k)) {
                exch(minIndex, k);
                k = minIndex;
            }else {
                break;
            }
        }
    }

    /**
     * 将索引i关联给值t，并进行存储
     * @param i
     * @param t
     */
    public void insert(int i, double t) {
        // 先判断当前索引i是否已经存了元素
        if(contains(i)) {
            System.out.println("当前索引" + i + "已存在元素");
            return;
        }
        // 插入
        n++;
        // 把t存到item的索引i处
        items[i] = t;
        // 直接将i存放到pq的最后一个元素
        pq[n] = i;
        // qp和pq是相反的
        qp[i] = n;
        swim(n);
    }

    public Integer delMin() {
        int minIndex = pq[1];
        exch(1, n);
        // 删除qp
        qp[pq[n]] = -1;
        // 删除pq中的值
        pq[n] = -1;
        // 删除items的值
        items[minIndex] = -9999;
        n--;
        sink(1);
        return minIndex;
    }

    /**
     * 把索引i关联的元素修改为t
     * @param i
     * @param t
     */
    public void changeItem(int i, double t) {
        items[i] = t;
        // 找到i在pq中的位置
        int k = qp[i];
        sink(k);
        swim(k);
    }

    public void delete(int i ) {
        // 找出i在pq中的索引
        int k = qp[i];
        // 把pq中索引k的值和索引n的值交换
        exch(k, n);
        // 删除qp索引pq[n]的值
        qp[pq[n]] = -1;
        // 删除pq索引n的值
        pq[n] = -1;
        items[i] = -9999;
        n--;
        sink(k);
        swim(k);
    }

    public static void main(String[] args) {
        Double[] arr = {3.15, 10.25, 2.22, 5.55};
        IndexMinPriorityQueue queue = new IndexMinPriorityQueue(4);
        for (int i = 0; i < arr.length; i++) {
            queue.insert(i, arr[i]);
        }
        System.out.println(queue.minIndex()); // 2
        queue.changeItem(2, 12);
        System.out.println(queue.minIndex()); // 0
        while (!queue.isEmpty()) {
            System.out.println(queue.delMin()); // 0312
        }
    }

}
