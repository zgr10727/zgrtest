package org.example;

//MyLinkedList类，继承MyNode类，实现Queue接口
public class MyLinkedList<T> extends MyNode<T> implements Queue<T> {
    private int count;
    private MyNode<T> head;
    private MyNode<T> tail;
    public void add(T value) {
        MyNode<T> node=new MyNode<>(value,null,null);
        if(this.count==0) {
            this.head=node;
            this.tail=node;
        }
        else {
            this.tail.next=node;
            this.tail=this.tail.next;
        }
        this.count++;
        System.out.println("add"+this.count);
    }

    public void delete(){
        System.out.println("delete"+this.count);
        if(this.count==1) {
            this.head=null;
            this.tail=null;
            this.count--;
            return;
        }
        this.head=this.head.next;
        this.head.prev=null;
        count--;
    }

    public void print(){
        if(this.count==0) {
            System.out.println("List is empty");
            return;
        }
        MyNode<T> node=this.head;
        int cnt=0;
        while(node!=null)
        {
            cnt++;
            System.out.println("item "+ cnt +": "+ node.value);
            node=node.next;
        }
    }

    @Override
    public void enqueue(T item) {
        add(item);
    }

    @Override
    public T dequeue() {
        T value=this.head.value;
        delete();
        return value;
    }

    @Override
    public T front() {
        return this.head.value;
    }

    @Override
    public boolean isEmpty() {
        return this.count==0;
    }

    @Override
    public T rear() {
        return this.tail.value;
    }
}
