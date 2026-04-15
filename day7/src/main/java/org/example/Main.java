package org.example;

public class Main {
    public static void main(String[] args) {
        System.out.printf("Hello and welcome!");

        for (int i = 1; i <= 5; i++) {
            System.out.println("i = " + i);
        }

        C c=new C();
        c.go();
    }

}

interface A {
    default void a(){
        System.out.println("A");
    }
}

class B{
    public void a(){
        System.out.println("B");
    }
}

class C extends B implements A{
    public void go(){
        a(); //默认调用父类的方法
        A.super.a(); //调用实现接口的方法
    }
}