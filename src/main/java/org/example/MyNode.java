package org.example;

//链表的基本定义，没有添加和删除节点
public class MyNode<T> {
    T value;
    MyNode<T> next;
    MyNode<T> prev;

    public MyNode() {
        this.value = null;
        this.next=null;
        this.prev=null;
    }

    public MyNode(T value) {
        this.value = value;
        this.next=null;
        this.prev=null;
    }

    public MyNode(T value, MyNode<T> next, MyNode<T> prev) {
        this.value = value;
        this.next=next;
        this.prev=prev;
    }
}
