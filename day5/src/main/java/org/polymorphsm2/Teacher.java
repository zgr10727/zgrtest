package org.polymorphsm2;

public class Teacher extends People{
    private String skill;
    public String test="teacher";

    public Teacher() {
        //子类构造器可以指定调用父类的构造方法，可以调用无参构造器，也可以调用有参构造器
        super(0, "","");
    }
    public Teacher(int age, String name, String sex, String skill) {
        // super(age, name, sex); //调用父类构造方法设置父类的私有属性
        // 也可以通过调用父类的setter方法设置父类的私有属性，不过比较麻烦
        super.setAge(age);
        super.setName(name);
        super.setSex(sex);
        this.skill = skill;
    }
    //重载父类方法
    @Override
    public void func() {
        System.out.println("Teacher");
        //子类可以通过getter和setter获取父类的私有属性
        System.out.println(this.getAge());
        System.out.println(this.getName());
        //同一个包的子类可以访问父类的protected属性
        this.sex="男";
        System.out.println(this.sex);
    }

    public void skill()
    {
        System.out.println("老师会教");
    }

    //重写父类的父类Object的toString方法
    @Override
    public String toString() {
        return "Teacher [toString()]";
    }
}
