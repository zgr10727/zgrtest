package org.polymorphsm2;


import lombok.Data;

@Data
public class People {
    //父类属性定义为私有，子类可以通过公有的getter和setter方法访问

    private int age;

    private String name;

    protected String sex;
    public String test="people";

    public People(){

    }

    public People(int age,String name,String sex){
        this.age = age;
        this.name = name;
        this.sex = sex;
    }

    public void func()
    {
        System.out.println("People");
        System.out.println(this.age);
        System.out.println(this.name);
    }

}
