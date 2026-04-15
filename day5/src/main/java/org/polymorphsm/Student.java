package org.polymorphsm;

public class Student extends People {
    public void study() {
        System.out.println("Student is studying");
    }
    @Override
    public void func() {
        System.out.println("Student");
    }
    public String toString() {
        return "Student";
    }
}
