package com.data.queue;

public class MinPriorityQueue {

    private Integer[] items;
    private int n;

    public MinPriorityQueue(int capacity) {
        items = new Integer[capacity + 1];
        n = 0;
    }

    private boolean less(int i, int j) {
        return items[i] < items[j];
    }

    public void exch(int i, int j) {
        int temp = items[i];
        items[i] = items[j];
        items[j] = temp;
    }

    public int size() {
        return n;
    }

    public boolean isEmpty() {
        return n == 0;
    }

    private void swim(int k) {
        while (k > 1) {
            if(less(k, k / 2)) {
                exch(k, k/2);
            }
            k = k / 2;
        }
    }

    private void sink(int k) {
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

    public void insert(Integer item) {
        n++;
        items[n] = item;
        swim(n);
    }

    public Integer delMin() {
        Integer min = items[1];
        exch(1, n);
        items[n] = null;
        n--;
        sink(1);
        return min;
    }

    public static void main(String[] args) {
        MinPriorityQueue heap = new MinPriorityQueue(11);
        heap.insert(5);
        heap.insert(1);
        heap.insert(2);
        heap.insert(8);
        heap.insert(7);
        heap.insert(9);
        heap.insert(11);
        heap.insert(4);
        heap.insert(6);
        heap.insert(10);
        heap.insert(3);
        while (heap.size() > 0) {
            int delValue = heap.delMin();
            System.out.println(delValue);
        }

    }
}
