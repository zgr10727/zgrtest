package org.example;

public class B extends AbstractTest {
    //一个类继承抽象类时，必须重写所有抽象方法
    @Override
    public void test()
    {
        System.out.println("B test");
    }
}
