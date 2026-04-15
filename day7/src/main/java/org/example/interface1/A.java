package org.example.interface1;

public interface A {
    //jdk8后新增的接口特性
    //默认方法：必须加default修饰，默认public，可以在接口内定义实体函数
    //要用接口的实现类的对象来调用
    default public void go()
    {
        System.out.println("A");
    }

    //私有方法(jdk 9之后才支持的)
    //私有的实例方法
    //只能使用接口中其他实例方法(默认方法)来调用它
    private void run(){
        System.out.println("A");
    }

    //静态方法，默认用public修饰
    //只能使用当前接口名来调用
    static void show(){
        System.out.println("A");
    }
}
