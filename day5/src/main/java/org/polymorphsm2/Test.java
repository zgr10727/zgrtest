package org.polymorphsm2;

public class Test {
    public void test()
    {
        People people = new People(20,"zgr","男");
        //同一个包下的类可以访问另一个类的protected属性
        System.out.println(people.sex);
    }
}
