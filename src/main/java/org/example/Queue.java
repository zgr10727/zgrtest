package org.example;

//队列接口，用MyLinkedList实现，定义抽象类，实现接口方法
public interface Queue<T> {
    void enqueue(T item);

    T dequeue();

    T front();

    T rear();

    boolean isEmpty();

}
