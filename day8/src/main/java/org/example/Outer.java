package org.example;

public class Outer {

    public static String schoolname="华中科技大学";

    public int age=12;

    public void run(){
        System.out.println("run");
    }

    //成员内部类：无static修饰，属于外部类的对象持有的
    public class Inner{
        //可以有自己的成员变量
        private String name;
        public int age=13;
        //无参构造器
        public Inner(){}
        //有参构造器
        public Inner(String name){
            this.name=name;
        }

        public void show(){
            System.out.println("show");
            System.out.println("name:"+schoolname); //成员内部类可以访问外部类的静态变量
            System.out.println("age:"+age); //成员内部类也可以访问外部类的实例变量
            run();
            System.out.println(this);
            System.out.println(Outer.this); //用Outer.this 来得到当前内部类所在的外部类对象
            System.out.println(this.age);
            System.out.println(Outer.this.age);
        }

        //也可以定义getter和setter方法
    }
}
