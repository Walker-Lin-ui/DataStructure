package com.data.list;

/**
 * 可变容量的顺序表
 */
public class SequenceList2 {

    /**
     * 存储元素的数组
     */
    private int[] elem;
    /**
     * 当前顺序表的长度
     * 这里的长度其实指的是数组中存储的元素个数
     */
    private int n;

    /**
     * 默认初始化的长度
     */
    private int initCapacity;

    public SequenceList2(int capacity) {
        elem = new int[capacity];
        n = 0;
        initCapacity = capacity;
    }

    /**
     * 清空顺序表
     */
    public void clear() {
        elem = new int[initCapacity];
        n = 0;
    }

    /**
     * 判断是否为空
     * @return
     */
    public boolean isEmpty() {
        return n==0;
    }

    public int length() {
        return n;
    }

    /**
     * 读取并返回顺序表弟index位置处的元素
     * 如果index超出索引，应给出提示，返回-1
     * @param index
     * @return
     */
    public int get(int index) {
        if(index < 0 || index >= n) {
            System.out.println("当前元素不存在");
            return -1;
        }
        return elem[index];
    }

    /**
     * 将元素v插入到顺序表index位置之前
     * @param index
     * @param v
     */
    public void insert(int index, int v) {
        if(index < 0 || index > n) {
            System.out.println("索引位置非法");
            return;
        }
        // 如果顺序表已经满了，扩容
        if(elem.length == n) {
            resize(elem.length * 2);
        }
        // 将index位置处所有元素向右移动一位
        for (int i = n; i > index; i--) {
            elem[i] = elem[i - 1];
        }
        // 将元素插入到index位置处
        elem[index] = v;
        n++;
    }

    /**
     * 向顺序表中添加一个元素，添加到最后
     * @param v
     */
    public void insert(int v) {
        insert(n, v);
    }

    /**
     * 删除并返回顺序表中第index处的元素
     * @param index
     * @return
     */
    public int remove(int index) {
        if(index < 0 || index >= n) {
            System.out.println("当前元素不存在");
            return -1;
        }
        // 获取要删除的元素
        int result = elem[index];
        // 删除
        for (int i = index; i < n-1; i++) {
            elem[i] = elem[i+1];
        }
        n--;
        elem[n] = 0;
        // 潘丹一下当前元素数量是否已经不足数组大小的1/4，如果满足，则缩小数组长度
        if(n > 0 && n <= elem.length / 4) {
            resize(elem.length / 2);
        }
        return result;
    }

    /**
     * 将内部维护的数组扩容为原来的2倍
     * @param size
     */
    public void resize(int size) {
        // 记录一下旧数组
        int[] old = elem;
        // 创建新数组
        elem = new int[size];
        // 将旧数组中的元素拷贝到新数组
        for (int i = 0; i < n; i++) {
            elem[i] = old[i];
        }
    }

    /**
     * 返回v在顺序表中首次出现的索引位置
     * @param v
     * @return
     */
    public int indexOf(int v) {
        for (int i = 0; i < n; i++) {
            if(elem[i] == v) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        SequenceList2 list = new SequenceList2(5);
        list.insert(1);
        list.insert(2);
        list.insert(3);
        list.insert(4);
        list.insert(5);
        list.insert(6);
        list.insert(7);
        list.remove(0);
        list.remove(0);
        list.remove(0);
        list.remove(0);
        list.remove(0);
    }

}
