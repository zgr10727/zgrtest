package org.polymorphsm;

public class Teacher extends People{
    @Override
    public void func()
    {
        System.out.println("Teacher");
    }

    public void skill()
    {
        System.out.println("Teach");
    }

    public String toString() {
        return "Teacher";
    }
}
