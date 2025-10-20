package com.data.list;

/**
 * 顺序表
 */
public class SequenceList {

    /**
     * 存储元素的数组
     */
    private int[] elem;
    /**
     * 当前顺序表的长度
     * 这里的长度其实指的是数组中存储的元素个数
     */
    private int n;

    public SequenceList(int capacity) {
        elem = new int[capacity];
        n = 0;
    }

    /**
     * 清空顺序表
     */
    public void clear() {
        elem = new int[elem.length];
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
        // 如果顺序表已经满了，就不能再插入元素了
        if(elem.length == n) {
            System.out.println("当前表已满");
            return;
        }
        if(index < 0 || index > n) {
            System.out.println("索引位置非法");
            return;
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
        return result;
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
        SequenceList list = new SequenceList(10);
        list.insert(10);
        list.insert(2);
        list.insert(5);
        list.insert(3);
        list.insert(2);
        list.insert(1, 40);
        System.out.println(list.get(2));
        System.out.println(list.indexOf(2));
        System.out.println(list.remove(3));
        System.out.println(list.get(3));
        System.out.println(list.length());
        list.clear();
        System.out.println(list.length());
    }

}
