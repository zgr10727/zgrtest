package org.example;

//抽象类
public abstract class AbstractTest {
    public AbstractTest() { //抽象类中可以定义构造方法

    }

    public int f(){ //抽象类中也可以定义非抽象方法，必须写方法体
        return 1;
    }

    public abstract void test();//抽象类中定义的抽象方法只能写方法签名，不能写方法体
}
