package org.example1;

import org.polymorphsm2.People;

public class Test{
    public void test()
    {
        People people = new People(20,"zgr","男");
        //不同包下的类不能访问另一个类的protected属性
    }
}
