package org.polymorphsm2;

public class Main {
    public static void main(String[] args) {
        People p=new People(16,"zgr","男");
        //调用子类构造器时，必须先调用父类构造器，再调用子类构造器
        Teacher t= new Teacher(38,"zhang","男","java");
        System.out.println(t); //输出对象时，默认调用父类Object的toString方法
        //重写toString方法后，输出对象时，默认调用重写后的toString方法


        People p1=new Teacher(26,"zhang","女","java");
        //多态：方法：编译看左边，运行看右边
        //成员变量：编译看左边，运行也看左边
        p1.func(); //就近原则，调用的是子类的方法，编译看左边，运行看右边
        System.out.println(p1.test); //这里输出的是父类的test属性，因为编译看左边，运行也看左边
        //p1.skill(); //编译错误
        //p1.setAge(26); //可以调用父类的setter方法设置父类的私有属性
        //p1.setSex("女"); //可以调用父类的setter方法设置父类的私有属性
        //p1.setName("li"); //可以调用父类的setter方法设置父类的私有属性
        System.out.println(p1); //输出对象时，就近原则，调用的是子类的toString方法

        //多态的前提：有继承/实现关系；存在父类引用子类对象，存在方法重写（必须）
        //多态是对象，方法的多态，不是成员变量的多态
    }
}