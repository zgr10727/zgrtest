package org.example;

public class Main {
    public static void main(String[] args) {
        System.out.printf("Hello and welcome!");
        A a=A.X;
        System.out.println(a); //输出名称X
        System.out.println(a.name()); //输出名称X
        System.out.println(a.ordinal()); //输出索引0
        func(a);
    }

    public static void func(A a)
    {
        switch (a) //使用switch判断枚举对象，case中可以省略枚举类名
        {
            case X:
                System.out.println("X");
                break;
            case Y:
                System.out.println("Y");
                break;
            case Z:
                System.out.println("Z");
                break;
        }
    }
}