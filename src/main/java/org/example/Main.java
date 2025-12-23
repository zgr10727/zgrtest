package org.example;
import java.util.*;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        /*
        System.out.println("Hello World");
        Scanner sc=new Scanner(System.in);
        int a,b;
        a=sc.nextInt();
        b=sc.nextInt();
        Calculate cal=new Calculate();
        int sum=cal.add(a,b);
        int sub=cal.sub(a,b);
        int mul=cal.mul(a,b);
        System.out.println("sum="+sum);
        System.out.println("sub="+sub);
        System.out.println("mul="+mul);
        NewCalculate nc=new NewCalculate("newcal",a,b);
        int newsum=nc.add(a,b);
        System.out.println("newsum="+newsum);
        int newsub=nc.sub(a,b);
        System.out.println("newsub="+newsub);*/
        // lambda类 在此为定义Runnable类的函数

        /*Thread t1= new Thread(() -> {
            System.out.println("Thread 1");
            synchronized (Main.class){
                try {
                    for(int i=0;i<10;i++) {
                        System.out.println("Thread 1: " + i);
                }
                } catch (Exception e) {
                }
            }
        });
        Thread t2= new Thread(() -> {
            System.out.println("Thread 2");
            synchronized (Main.class) {
                try {
                    for (int i = 0; i < 10; i++) {
                        System.out.println("Thread 2: " + i);
                    }
                } catch (Exception e) {
                }
            }
        });

        t1.start();
        t2.start();*/

        MyLinkedList<Integer> list=new MyLinkedList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.print();
        list.delete();
        list.delete();
        list.delete();
        list.print();
        Queue<Double> q=new MyLinkedList<>();
        q.enqueue(1.1);
        q.enqueue(2.2);
        q.enqueue(3.3);
        double d=q.dequeue();
        System.out.println("dequeue:"+d);
        double f=q.front();
        double r=q.rear();
        System.out.println("front:"+f);
        System.out.println("rear:"+r);
    }
}